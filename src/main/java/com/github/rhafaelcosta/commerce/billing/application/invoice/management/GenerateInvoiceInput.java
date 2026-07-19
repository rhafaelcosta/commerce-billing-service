package com.github.rhafaelcosta.commerce.billing.application.invoice.management;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GenerateInvoiceInput{

    private String orderId;

    @NotNull
    private UUID customerId;

    @NotNull
    private PaymentSettingsInput paymentSettings;

    @Valid
    @NotNull
    private PayerData payer;

    @NotEmpty
    private List<LineItemInput> items;

}