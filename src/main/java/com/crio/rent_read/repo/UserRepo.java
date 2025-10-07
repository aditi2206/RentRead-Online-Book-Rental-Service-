package com.crio.rent_read.repo;

import java.util.Optional;
import com.crio.rent_read.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    
}
