package com.shivamdenge.apppilot_ai.service.Implementation;

import com.shivamdenge.apppilot_ai.dto.subscription.PlanResponseDTO;
import com.shivamdenge.apppilot_ai.service.PlanService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanServiceImpl implements PlanService {
    @Override
    public List<PlanResponseDTO> getAllActivePlans() {
        return List.of();
    }
}
