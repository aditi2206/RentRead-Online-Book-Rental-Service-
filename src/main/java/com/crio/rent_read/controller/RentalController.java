package com.crio.rent_read.controller;

import java.util.List;
import com.crio.rent_read.dto.RentalResponse;
import com.crio.rent_read.service.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    @Autowired
    private RentalService rentalService;

    @PostMapping("/users/{userId}/books/{bookId}")
    public ResponseEntity<RentalResponse> rentBook(@PathVariable Long userId,
                                                   @PathVariable Long bookId) {
        RentalResponse response = rentalService.rentBook(userId, bookId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{rentalId}")
    public ResponseEntity<Void> returnBook(@PathVariable Long rentalId) {
        rentalService.returnBook(rentalId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/active-rentals/users/{userId}")
    public ResponseEntity<List<RentalResponse>> getActiveRentals(@PathVariable Long userId) {
        List<RentalResponse> activeRentals = rentalService.getActiveRentalsForUser(userId);
        return ResponseEntity.ok(activeRentals);
    }

    
}
