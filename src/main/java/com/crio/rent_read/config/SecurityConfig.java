package com.crio.rent_read.config;

import lombok.RequiredArgsConstructor;
import com.crio.rent_read.security.CustomAccessDeniedHandler;
import com.crio.rent_read.security.UserDetailsServiceImpl;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {
    
    private final UserDetailsServiceImpl userDetailsService;
    private final CustomAccessDeniedHandler customAccessDeniedHandler;

    // public SecurityConfig(UserDetailsServiceImpl userDetailsService,
    //                       CustomAccessDeniedHandler customAccessDeniedHandler) {
    //     this.userDetailsService = userDetailsService;
    //     this.customAccessDeniedHandler = customAccessDeniedHandler;
    // }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/signup", "/auth/login").permitAll()

               
                .requestMatchers(HttpMethod.GET, "/books/**").hasAnyRole("USER", "ADMIN")

                
                .requestMatchers(HttpMethod.POST, "/books/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/books/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/books/**").hasRole("ADMIN")

                .anyRequest().authenticated()
            )
            .userDetailsService(userDetailsService)
            .httpBasic()
            .and()
            .exceptionHandling(ex -> ex
                .accessDeniedHandler(customAccessDeniedHandler) 
            );

        return http.build();
    }
}

    

