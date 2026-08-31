package com.shivamdenge.apppilot_ai.dto.project;

import jakarta.validation.constraints.NotBlank;

public record ProjectRequestDTO(
        @NotBlank String name
) {
}
