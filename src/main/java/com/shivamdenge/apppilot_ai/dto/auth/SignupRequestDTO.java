package com.shivamdenge.apppilot_ai.dto.auth;

public record SignupRequestDTO(
        String email,
        String name,
        String password
) {
}
