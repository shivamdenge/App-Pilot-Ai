package com.shivamdenge.apppilot_ai.mapper;

import com.shivamdenge.apppilot_ai.dto.subscription.PlanResponseDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.SubscriptionResponseDTO;
import com.shivamdenge.apppilot_ai.entity.Plan;
import com.shivamdenge.apppilot_ai.entity.Subscription;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubscriptionMapper {

    SubscriptionResponseDTO toSubscriptionResponse(Subscription subscription);

    PlanResponseDTO toPlanResponse(Plan plan);
}