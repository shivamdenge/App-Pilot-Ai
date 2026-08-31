package com.shivamdenge.apppilot_ai.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupRequestDTO(
       @Email @NotBlank String username,
       @NotBlank String name,
       @Size(min = 5,max = 50) String password
) {
}
