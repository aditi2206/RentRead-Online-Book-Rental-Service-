package com.crio.rent_read.security;

import com.crio.rent_read.entity.User;
import com.crio.rent_read.exception.UserNotFoundException;
import com.crio.rent_read.repo.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepo userRepo;

    @Autowired
    public UserDetailsServiceImpl(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        
        User user = userRepo.findByEmail(email)
                    .orElseThrow(() -> new UserNotFoundException("User not found!"));

        String roleName = user.getRole().name(); 

        return org.springframework.security.core.userdetails.User.withUsername(user.getEmail())
                    .password(user.getPassword())     
                    .roles(roleName)     
                    .build();
    }
    
}
