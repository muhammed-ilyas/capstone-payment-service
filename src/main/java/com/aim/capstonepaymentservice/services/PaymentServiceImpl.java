package com.aim.capstonepaymentservice.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentGatewaySelector paymentGatewaySelector;

    @Override
    public String initiatePayment() {
        return paymentGatewaySelector
                .select()
                .generatePaymentLink();
    }
}
