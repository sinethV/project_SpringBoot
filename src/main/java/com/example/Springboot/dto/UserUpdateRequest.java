package com.example.usersapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class UserUpdateRequest {

    @Size(min = 3, max = 50)
    private String username;

    @Email
    private String email;

    private String firstName;
    private String lastName;

    @Size(min = 6)
    private String password;

    private Boolean enabled;

    private Set<String> roles;
}
