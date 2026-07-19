package com.github.rhafaelcosta.commerce.billing.infrastructure.payment.fastpay.webhook;

import com.github.rhafaelcosta.commerce.billing.application.invoice.management.InvoiceManagementApplicationService;
import com.github.rhafaelcosta.commerce.billing.infrastructure.payment.fastpay.FastpayEnumConverter;
import com.github.rhafaelcosta.commerce.billing.infrastructure.payment.fastpay.FastpayPaymentStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class FastpayWebhookHandler {

    private final InvoiceManagementApplicationService invoiceManagementApplicationService;

    public void process(FastpayPaymentWebhookEvent event) {
        log.info("Processing webhook event: {}", event);
        invoiceManagementApplicationService.updatePaymentStatus(
                UUID.fromString(event.getReferenceCode()),
                FastpayEnumConverter.convert(FastpayPaymentStatus.valueOf(event.getStatus()))
        );
    }

}