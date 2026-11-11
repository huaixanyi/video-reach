package com.videoreach.integration.stripe;

import org.springframework.stereotype.Component;

@Component
public class StripeAdapter {

    public String getPlatformName() {
        return "stripe";
    }
}
