package com.github.rhafaelcosta.commerce.billing.application.invoice.query;

import com.github.rhafaelcosta.commerce.billing.application.invoice.AbstractApplicationIT;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.Invoice;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.InvoiceRepository;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.InvoiceTestDataBuilder;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.PaymentMethod;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class InvoiceQueryServiceIT extends AbstractApplicationIT {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private InvoiceQueryService invoiceQueryService;

    @Test
    void shouldFindByOrderId() {
        Invoice invoice = InvoiceTestDataBuilder.anInvoice().build();
        invoice.changePaymentSettings(PaymentMethod.GATEWAY_BALANCE, null);
        invoiceRepository.saveAndFlush(invoice);
        InvoiceOutput invoiceOutput = invoiceQueryService.findByOrderId(invoice.getOrderId());

        Assertions.assertThat(invoiceOutput.getId()).isEqualTo(invoice.getId());
    }

}