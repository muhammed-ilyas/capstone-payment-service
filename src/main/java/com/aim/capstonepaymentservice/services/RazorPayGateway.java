package com.aim.capstonepaymentservice.services;

import org.springframework.stereotype.Service;

@Service
public class RazorPayGateway implements PaymentGateway {

    @Override
    public String generatePaymentLink() {
        return "";
    }
}
