package com.github.rhafaelcosta.commerce.billing.infrastructure.listener;

import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.InvoiceCanceledEvent;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.InvoiceIssuedEvent;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.InvoicePaidEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class InvoiceEventListener {

    @EventListener
    public void listen(InvoiceIssuedEvent event) {

    }

    @EventListener
    public void listen(InvoiceCanceledEvent event) {

    }

    @EventListener
    public void listen(InvoicePaidEvent event) {

    }

}