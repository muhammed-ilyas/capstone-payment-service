package com.aim.capstonepaymentservice.configs;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class StripeConfig {

    private final Environment environment;

    public StripeConfig(Environment environment) {
        this.environment = environment;
    }

    public String getApiKey() {
        String apiKey = environment.getProperty("stripe.api.key");
        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalStateException("Stripe API key is not configured");
        }
        return apiKey;
    }
}
