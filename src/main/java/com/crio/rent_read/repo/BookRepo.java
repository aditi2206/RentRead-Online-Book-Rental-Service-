package com.crio.rent_read.repo;

import com.crio.rent_read.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepo extends JpaRepository<Book, Long> {
    
}
