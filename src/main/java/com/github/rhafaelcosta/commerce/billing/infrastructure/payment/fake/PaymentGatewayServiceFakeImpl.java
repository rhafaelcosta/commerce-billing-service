package com.github.rhafaelcosta.commerce.billing.infrastructure.payment.fake;

import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.PaymentMethod;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.payment.Payment;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.payment.PaymentGatewayService;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.payment.PaymentRequest;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.payment.PaymentStatus;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@ConditionalOnProperty(name = "commerce.integrations.payment.provider", havingValue = "FAKE")
public class PaymentGatewayServiceFakeImpl implements PaymentGatewayService {

    @Override
    public Payment capture(PaymentRequest request) {
        return Payment.builder()
                .invoiceId(request.getInvoiceId())
                .status(PaymentStatus.PAID)
                .method(request.getMethod())
                .gatewayCode(UUID.randomUUID().toString())
                .build();
    }

    @Override
    public Payment findByCode(String gatewayCode) {
        return Payment.builder()
                .invoiceId(UUID.randomUUID())
                .status(PaymentStatus.PAID)
                .method(PaymentMethod.GATEWAY_BALANCE)
                .gatewayCode(UUID.randomUUID().toString())
                .build();
    }

}