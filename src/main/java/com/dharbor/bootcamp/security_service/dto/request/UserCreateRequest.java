package com.dharbor.bootcamp.security_service.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserCreateRequest {
    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min=8, max=14)
    private String password;

    @NotNull
    private String firstName;

    @NotNull
    private String lastName;
}