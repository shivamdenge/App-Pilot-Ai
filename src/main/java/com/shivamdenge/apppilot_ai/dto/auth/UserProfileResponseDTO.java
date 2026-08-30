package com.shivamdenge.apppilot_ai.dto.auth;

public record UserProfileResponseDTO(
        Long id,
        String email,
        String name,
        String avatarUrl
) {
}
