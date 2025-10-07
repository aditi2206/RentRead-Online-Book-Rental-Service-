package com.crio.rent_read.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;


@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
            AccessDeniedException accessDeniedException) throws IOException, ServletException {
                response.setContentType("application/json");
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        
                Map<String, Object> error = new LinkedHashMap<>();
                error.put("message", "Access Denied: You don't have permission to perform this action");
                error.put("httpStatus", HttpStatus.FORBIDDEN);
                error.put("localDateTime", LocalDateTime.now().toString());
        
                new ObjectMapper().writeValue(response.getOutputStream(), error);
            }
    }
 
    

