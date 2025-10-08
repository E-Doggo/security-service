package com.dharbor.bootcamp.security_service.dto.response;

import lombok.*;

@Getter
@Setter
public final class UserResponse {
    private Long id;

    private String email;

    private String firstName;

    private String lastName;

    private String password;
}

