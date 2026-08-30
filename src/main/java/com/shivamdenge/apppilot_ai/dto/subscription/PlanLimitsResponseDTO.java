package com.shivamdenge.apppilot_ai.dto.subscription;

public record PlanLimitsResponseDTO(
        String planName,
        Integer maxTokensPerDay,
        Integer maxProjects,
        Boolean unlimitedAi
) {
}
