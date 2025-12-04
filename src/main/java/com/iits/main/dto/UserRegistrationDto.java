package com.iits.main.dto;

 
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserRegistrationDto {
    private String username;
    private String password;
    private String email;
    private String role; // single role name
}
