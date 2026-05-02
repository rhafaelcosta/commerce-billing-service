package com.github.rhafaelcosta.commerce.billing.domain.model.invoice.payment;

public interface PaymentGatewayService {

    Payment capture(PaymentRequest request);

    Payment findByCode(String gatewayCode);

}