package com.aim.capstonepaymentservice.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/webhooks")
public class WebhookController {

    @PostMapping("/stripe/webhook")
    public void handleStripeWebhook(@RequestBody Object object) {
        // Placeholder for handling Stripe webhook events
        System.out.println("Received Stripe webhook event: " + object);
    }
}
