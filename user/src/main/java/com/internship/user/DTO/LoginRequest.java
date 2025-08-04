package com.internship.user.DTO;
import jakarta.validation.constraints.*;

public record LoginRequest(
    @Email String email,
    @NotBlank String password
) {}