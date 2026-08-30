package com.shivamdenge.apppilot_ai.dto.project;

import java.time.Instant;

public record ProjectSummaryResponseDTO(
        Long id,
        String projectName,
        Instant createdAt,
        Instant updatedAt
) {
}
