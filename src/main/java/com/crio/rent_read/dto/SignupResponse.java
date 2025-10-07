package com.crio.rent_read.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.crio.rent_read.entity.Role;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignupResponse {

   private Long id;

   private String firstName;

   private String lastName;

   private String email;
    
   private Role role;
    
}
