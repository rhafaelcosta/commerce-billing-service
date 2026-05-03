package com.github.rhafaelcosta.commerce.billing.application.invoice.query;

public interface InvoiceQueryService {

    InvoiceOutput findByOrderId(String orderId);

}
