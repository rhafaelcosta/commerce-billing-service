package com.github.rhafaelcosta.commerce.billing.infrastructure.payment.fastpay.webhook;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/webhooks/fastpay")
public class FastpayWebhookController {

    private final FastpayWebhookHandler fastpayWebhookHandler;

    @PostMapping
    public void receive(@Valid @RequestBody FastpayPaymentWebhookEvent event) {
        fastpayWebhookHandler.process(event);
    }

}