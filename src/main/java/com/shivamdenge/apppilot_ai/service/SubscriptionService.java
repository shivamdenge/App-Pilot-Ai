package com.shivamdenge.apppilot_ai.service;

import com.shivamdenge.apppilot_ai.dto.subscription.CheckoutRequestDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.CheckoutResponseDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.PortalResponseDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.SubscriptionResponseDTO;
import com.shivamdenge.apppilot_ai.enums.SubscriptionStatus;

import java.time.Instant;

public interface SubscriptionService {
    SubscriptionResponseDTO getCurrentSubscription();

    void activateSubscription(Long userId, Long planId, String subscriptionId, String customerId);

    void updateSubscription(String subscriptionId, SubscriptionStatus status, Instant periodStart, Instant periodEnd, Boolean cancelAtPeriodEnd, Long planId);

    void cancelSubscription(String gatewaySubscriptionId);

    void renewSubscriptionPeriod(String subId, Instant periodStart, Instant periodEnd);

    void markSubscriptionPastDue(String subId);;

    boolean canCreateNewProject();


}
