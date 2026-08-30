package com.shivamdenge.apppilot_ai.service.Implementation;

import com.shivamdenge.apppilot_ai.dto.subscription.PlanLimitsResponseDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.UsageTodayResponseDTO;
import com.shivamdenge.apppilot_ai.service.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageTodayResponseDTO getTodayUsageOfUser(Long userId) {
        return null;
    }

    @Override
    public PlanLimitsResponseDTO getCurrentSubscriptionLimitsOfUser(Long userId) {
        return null;
    }
}
