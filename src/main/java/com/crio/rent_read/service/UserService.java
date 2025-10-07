package com.crio.rent_read.service;

import com.crio.rent_read.dto.LoginRequest;
import com.crio.rent_read.dto.SignupRequest;
import com.crio.rent_read.dto.SignupResponse;
import com.crio.rent_read.entity.Role;
import com.crio.rent_read.entity.User;
import com.crio.rent_read.exception.InvalidCredentialsException;
import com.crio.rent_read.exception.UserAlreadyExistsException;
import com.crio.rent_read.exception.UserNotFoundException;
import com.crio.rent_read.repo.UserRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper mapper;

    @Autowired
    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder, ModelMapper mapper) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.mapper = mapper;
    }

    public SignupResponse createUser(SignupRequest request){
        if (userRepo.findByEmail(request.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("User with email " + request.getEmail() + " already exists");
        }
        
        User user = new User();
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        if(request.getRole() == null){
            user.setRole(Role.USER);
        }
        else {
            user.setRole(request.getRole());
        }
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepo.save(user);

        return mapper.map(user, SignupResponse.class);

    }

    public SignupResponse loginUser(LoginRequest req){
        User user = userRepo.findByEmail(req.getEmail())
                    .orElseThrow(() -> new UserNotFoundException("User not found"));

        if(!passwordEncoder.matches(req.getPassword(), user.getPassword())){
            throw new InvalidCredentialsException("Invalid password!");
        }

        return mapper.map(user, SignupResponse.class);
    }
    





    
}
