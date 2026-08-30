package com.shivamdenge.apppilot_ai.service;

import com.shivamdenge.apppilot_ai.dto.subscription.PlanLimitsResponseDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.UsageTodayResponseDTO;

public interface UsageService {
    UsageTodayResponseDTO getTodayUsageOfUser(Long userId);

    PlanLimitsResponseDTO getCurrentSubscriptionLimitsOfUser(Long userId);
}
