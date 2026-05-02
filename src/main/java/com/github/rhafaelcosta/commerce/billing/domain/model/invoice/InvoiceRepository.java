package com.github.rhafaelcosta.commerce.billing.domain.model.invoice;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface InvoiceRepository extends JpaRepository<Invoice, UUID> {

    boolean existsByOrderId(String orderId);
}