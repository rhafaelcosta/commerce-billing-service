package com.github.rhafaelcosta.commerce.billing.infrastructure.persistence.invoice;

import com.github.rhafaelcosta.commerce.billing.application.invoice.query.InvoiceOutput;
import com.github.rhafaelcosta.commerce.billing.application.invoice.query.InvoiceQueryService;
import com.github.rhafaelcosta.commerce.billing.application.utility.Mapper;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.Invoice;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.InvoiceNotFoundException;
import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InvoiceQueryServiceImpl implements InvoiceQueryService {

    private final Mapper mapper;
    private final InvoiceRepository invoiceRepository;

    @Override
    public InvoiceOutput findByOrderId(String orderId) {
        Invoice invoice = invoiceRepository.findByOrderId(orderId).orElseThrow(InvoiceNotFoundException::new);
        return mapper.convert(invoice, InvoiceOutput.class);
    }

}