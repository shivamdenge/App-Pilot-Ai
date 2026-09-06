package com.shivamdenge.apppilot_ai.service.Implementation;

import com.shivamdenge.apppilot_ai.dto.subscription.CheckoutRequestDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.CheckoutResponseDTO;
import com.shivamdenge.apppilot_ai.dto.subscription.PortalResponseDTO;
import com.shivamdenge.apppilot_ai.entity.Plan;
import com.shivamdenge.apppilot_ai.entity.User;
import com.shivamdenge.apppilot_ai.error.ResourceNotFoundException;
import com.shivamdenge.apppilot_ai.repository.PlanRepository;
import com.shivamdenge.apppilot_ai.repository.UserRepository;
import com.shivamdenge.apppilot_ai.security.AuthUtil;
import com.shivamdenge.apppilot_ai.service.PaymentProcessor;
import com.stripe.exception.StripeException;
import com.stripe.model.Customer;
import com.stripe.model.StripeObject;
import com.stripe.model.checkout.Session;
import com.stripe.param.CustomerCreateParams;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class StripePaymentProcessor implements PaymentProcessor {

    private final PlanRepository planRepository;
    private final UserRepository userRepository;
    private final AuthUtil authUtil;


    @Override
    public CheckoutResponseDTO createCheckoutSessionUrl(CheckoutRequestDTO request) {

        Plan plan = planRepository.findById(request.planId()).orElseThrow(() -> new ResourceNotFoundException("Plan", request.planId().toString()));

        Long userId = authUtil.getCurrentUserId();

        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("user", userId.toString()));

        try {

            // 1. Get existing Stripe customer or create a new one
            String stripeCustomerId = user.getStripeCustomerId(); //from db

            if (stripeCustomerId == null || stripeCustomerId.isBlank()) {

                CustomerCreateParams customerParams = CustomerCreateParams.builder().setEmail(user.getUsername()).setName(user.getName()).build();

                Customer customer = Customer.create(customerParams);

                stripeCustomerId = customer.getId();

                // 2. Save Stripe customer ID in your DB
                user.setStripeCustomerId(stripeCustomerId);
                userRepository.save(user);
            }

            // 3. Create Checkout Session
            SessionCreateParams params = SessionCreateParams.builder().setMode(SessionCreateParams.Mode.SUBSCRIPTION).setCustomer(stripeCustomerId).setSuccessUrl("http://localhost:8080/success").setCancelUrl("http://localhost:8080/cancel").putMetadata("user_id", userId.toString()).putMetadata("plan_id", plan.getId().toString()).addLineItem(SessionCreateParams.LineItem.builder().setPrice(plan.getStripePriceId()).setQuantity(1L).build()).setSubscriptionData(SessionCreateParams.SubscriptionData.builder().setBillingMode(SessionCreateParams.SubscriptionData.BillingMode.builder().setType(SessionCreateParams.SubscriptionData.BillingMode.Type.FLEXIBLE).build()).build()).build();

            Session session = Session.create(params);

            return new CheckoutResponseDTO(session.getUrl());

        } catch (StripeException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public PortalResponseDTO openCustomerPortal() {
        return null;
    }

    @Override
    public void handleWebhookEvent(String type, StripeObject stripeObject, Map<String, String> metadata) {
        log.info("type");
    }
}
