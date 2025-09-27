package com.aim.capstonepaymentservice.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PaymentGatewaySelectorImpl implements PaymentGatewaySelector {

    private final RazorPayGateway razorPayGateway;
    private final StripeGateway stripeGateway;

    @Override
    public PaymentGateway select() {
        // Some logic to select payment gateway dynamically
        // If test-transaction-stripe succeeds, select stripeGateway as default gateway
        // Else if test-transaction-razorpay succeeds, select razorpay gateway as default

        return stripeGateway;
    }
}
