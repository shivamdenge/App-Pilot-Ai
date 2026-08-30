package com.shivamdenge.apppilot_ai.service.Implementation;

import com.shivamdenge.apppilot_ai.dto.subscription.CheckoutRequestDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.CheckoutResponseDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.PortalResponseDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.SubscriptionResponseDTO;
import com.shivamdenge.apppilot_ai.service.SubscriptionService;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public SubscriptionResponseDTO getCurrentSubscription(Long userId) {
        return null;
    }

    @Override
    public CheckoutResponseDTO createCheckoutSessionUrl(CheckoutRequestDTO request, Long userId) {
        return null;
    }

    @Override
    public PortalResponseDTO openCustomerPortal(Long userId) {
        return null;
    }
}
