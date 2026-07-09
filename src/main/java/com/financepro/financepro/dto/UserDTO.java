package com.financepro.financepro.dto;

import com.financepro.financepro.enums.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserDTO {

    @NotBlank(message = "Name cannot be empty")
    private String fullName;

    @Email(message = "Invalid Email")
    private String email;

    @NotBlank(message = "Password cannot be empty")
    private String password;

    private UserRole role;
}