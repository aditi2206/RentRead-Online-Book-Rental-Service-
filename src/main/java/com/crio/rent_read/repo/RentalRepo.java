package com.crio.rent_read.repo;

import java.util.List;
import com.crio.rent_read.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RentalRepo extends JpaRepository<Rental, Long>  {

    long countByUserIdAndReturnDateIsNull(Long userId);
    List<Rental> findByUserIdAndReturnDateIsNull(Long userId);
    
}
