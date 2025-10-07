package com.crio.rent_read.controller;

import com.crio.rent_read.dto.LoginRequest;
import com.crio.rent_read.dto.SignupRequest;
import com.crio.rent_read.dto.SignupResponse;
import com.crio.rent_read.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    

    @PostMapping("/signup")
    public ResponseEntity<SignupResponse> signup(@RequestBody SignupRequest req){
        
        SignupResponse user = userService.createUser(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
        
    }

    @PostMapping("/login")
    public ResponseEntity<SignupResponse> login(@RequestBody LoginRequest req){
        SignupResponse loginUser = userService.loginUser(req);
        return ResponseEntity.ok(loginUser);

    }


    
}
