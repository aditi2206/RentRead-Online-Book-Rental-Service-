package com.crio.rent_read.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import com.crio.rent_read.dto.BookResponse;
import com.crio.rent_read.dto.RentalResponse;
import com.crio.rent_read.entity.AvailabilityStatus;
import com.crio.rent_read.entity.Book;
import com.crio.rent_read.entity.Rental;
import com.crio.rent_read.entity.User;
import com.crio.rent_read.exception.RentalLimitExceededException;
import com.crio.rent_read.exception.ResourceNotFoundException;
import com.crio.rent_read.repo.BookRepo;
import com.crio.rent_read.repo.RentalRepo;
import com.crio.rent_read.repo.UserRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RentalService {

    @Autowired
    private RentalRepo rentalRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private ModelMapper mapper;

    
    public RentalResponse rentBook(Long userId, Long bookId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
    
        if (book.getAvailabilityStatus() == AvailabilityStatus.UNAVAILABLE) {
            throw new RuntimeException("Book is already rented");
        }
    
        long activeRentals = rentalRepo.countByUserIdAndReturnDateIsNull(userId);
        if (activeRentals >= 2) {
            throw new RentalLimitExceededException("User has already reached maximum book rental limit!");
        }
    
        book.setAvailabilityStatus(AvailabilityStatus.UNAVAILABLE);
    
        Rental rental = new Rental();
        rental.setUser(user);
        rental.setBook(book);
        rental.setRentedAt(LocalDate.now());
        rental.setReturnDate(null);
    
        rentalRepo.save(rental);
        bookRepo.save(book);
    
        return new RentalResponse(
                rental.getId(),
                new BookResponse(
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getGenre(),
                    book.getAvailabilityStatus()
                ),
                rental.getRentedAt(),
                rental.getReturnDate()
            );
    }

    public void returnBook(Long rentalId) {
        Rental rental = rentalRepo.findById(rentalId)
                .orElseThrow(() -> new ResourceNotFoundException("Rental not found"));
    
        if (rental.getReturnDate() != null) {
            throw new RuntimeException("Book already returned");
        }
    
        rental.setReturnDate(LocalDate.now());
    
        Book book = rental.getBook();
        book.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
    
        rentalRepo.save(rental);
        bookRepo.save(book);
    }

    public List<RentalResponse> getActiveRentalsForUser(Long userId) {
        List<Rental> rentals = rentalRepo.findByUserIdAndReturnDateIsNull(userId);

        return rentals.stream()
                .map(rental -> new RentalResponse(
                        rental.getId(),
                        new BookResponse(
                            rental.getBook().getId(),
                            rental.getBook().getTitle(),
                            rental.getBook().getAuthor(),
                            rental.getBook().getGenre(),
                            rental.getBook().getAvailabilityStatus()
                        ),
                        rental.getRentedAt(),
                        rental.getReturnDate()
                ))
                .collect(Collectors.toList());
    }
    
    
    
}
