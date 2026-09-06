package com.shivamdenge.apppilot_ai.service;

import com.shivamdenge.apppilot_ai.dto.subscription.CheckoutRequestDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.CheckoutResponseDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.PortalResponseDTO;
import com.stripe.model.StripeObject;

import java.util.Map;

public interface PaymentProcessor {
    CheckoutResponseDTO createCheckoutSessionUrl(CheckoutRequestDTO request);

    PortalResponseDTO openCustomerPortal();

    void handleWebhookEvent(String type, StripeObject stripeObject, Map<String, String> metadata);
}
