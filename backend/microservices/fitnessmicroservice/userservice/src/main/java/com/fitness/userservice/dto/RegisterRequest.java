package com.fitness.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "Email is reqd")
    @Email(message = "invalid email format")
    private String email;
    @NotBlank(message = "pass is reqd")
    @Size(min=6,message = "pass mustve 6 char")
    private String password;
    private String firstName;
    private String keycloakId;
    private String lastName;
}

