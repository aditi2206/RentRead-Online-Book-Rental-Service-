package com.crio.rent_read;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.crio.rent_read.dto.SignupRequest;
import com.crio.rent_read.dto.SignupResponse;
import com.crio.rent_read.entity.Role;
import com.crio.rent_read.entity.User;
import com.crio.rent_read.exception.UserAlreadyExistsException;
import com.crio.rent_read.repo.UserRepo;
import com.crio.rent_read.service.UserService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

class UserServiceTest {

    @Mock
    private UserRepo userRepo;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private ModelMapper mapper;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateUser_Success() {
        
        SignupRequest request = new SignupRequest();
        request.setEmail("test@example.com");
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setPassword("password123");
        request.setRole(Role.USER);

        User user = new User();
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setRole(Role.USER);
        user.setPassword("encodedPassword");

        SignupResponse response = new SignupResponse();
        response.setEmail(request.getEmail());
        response.setFirstName(request.getFirstName());
        response.setLastName(request.getLastName());

        when(userRepo.findByEmail(request.getEmail())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(request.getPassword())).thenReturn("encodedPassword");
        when(mapper.map(any(User.class), eq(SignupResponse.class))).thenReturn(response);

        
        SignupResponse result = userService.createUser(request);

        
        assertNotNull(result);
        assertEquals("test@example.com", result.getEmail());
        verify(userRepo, times(1)).save(any(User.class));
    }

    @Test
    void testCreateUser_UserAlreadyExists() {
        // given
        SignupRequest request = new SignupRequest();
        request.setEmail("existing@example.com");

        when(userRepo.findByEmail(request.getEmail())).thenReturn(Optional.of(new User()));

        // when + then
        assertThrows(UserAlreadyExistsException.class, () -> userService.createUser(request));
        verify(userRepo, never()).save(any(User.class));
    }
}

