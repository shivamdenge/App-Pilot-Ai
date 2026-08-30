package com.shivamdenge.apppilot_ai.dto.subscription;

public record UsageTodayResponseDTO(
        Integer tokensUsed,
        Integer tokensLimit,
        Integer previewsRunning,
        Integer previewsLimit
) {
}
