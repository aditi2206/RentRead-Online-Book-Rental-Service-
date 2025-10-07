package com.crio.rent_read.service;

import com.crio.rent_read.dto.BookRequest;
import com.crio.rent_read.dto.BookResponse;
import com.crio.rent_read.entity.AvailabilityStatus;
import com.crio.rent_read.entity.Book;
import com.crio.rent_read.exception.ResourceNotFoundException;
import com.crio.rent_read.repo.BookRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private ModelMapper mapper;


    public BookResponse createBook(BookRequest req){
        Book newbook = new Book();
        newbook.setTitle(req.getTitle());
        newbook.setAuthor(req.getAuthor());
        newbook.setGenre(req.getGenre());
        newbook.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);

        bookRepo.save(newbook);

        return mapper.map(newbook, BookResponse.class);

        
    }

    public BookResponse updateBook(Long book_id, BookRequest updatebook){
        Book book = bookRepo.findById(book_id)
                    .orElseThrow(() -> new ResourceNotFoundException("Book does not exist!"));

        if(updatebook.getTitle() != null){
            book.setTitle(updatebook.getTitle());
        }
        if(updatebook.getAuthor() != null){
            book.setAuthor(updatebook.getAuthor());
        }
        if(updatebook.getGenre() != null){
            book.setGenre(updatebook.getGenre());
        }
        if(updatebook.getAvailabilityStatus() != null){
            book.setAvailabilityStatus(updatebook.getAvailabilityStatus());
        }

        bookRepo.save(book);

        return mapper.map(book, BookResponse.class);
    }

    public void deleteBook(Long id){
        Book book = bookRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Book does not exist!"));

        bookRepo.delete(book);

    }
    
}
