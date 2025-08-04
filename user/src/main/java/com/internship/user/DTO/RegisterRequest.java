package com.internship.user.DTO;
import jakarta.validation.constraints.*;
import com.internship.user.Entity.Role;

public record RegisterRequest (
    @NotBlank String name,
    @Email String email,
    @NotBlank String password,
    Role role
) {}