package com.shivamdenge.apppilot_ai.service;

import com.shivamdenge.apppilot_ai.dto.subscription.CheckoutRequestDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.CheckoutResponseDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.PortalResponseDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.SubscriptionResponseDTO;

public interface SubscriptionService {
    SubscriptionResponseDTO getCurrentSubscription(Long userId);

    CheckoutResponseDTO createCheckoutSessionUrl(CheckoutRequestDTO request, Long userId);

    PortalResponseDTO openCustomerPortal(Long userId);
}
