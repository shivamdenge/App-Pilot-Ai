package com.shivamdenge.apppilot_ai.dto.subscription;

public record PlanResponseDTO( Long id,
                               String name,
                               Integer maxProjects,
                               Integer maxTokensPerDay,
                               Boolean unlimitedAi,
                               String price) {
}
