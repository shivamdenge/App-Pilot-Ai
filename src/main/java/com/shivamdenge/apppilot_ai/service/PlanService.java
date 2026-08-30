package com.shivamdenge.apppilot_ai.service;

import com.shivamdenge.apppilot_ai.dto.subscription.PlanResponseDTO;

import java.util.List;

public interface PlanService {
    List<PlanResponseDTO> getAllActivePlans();
}
