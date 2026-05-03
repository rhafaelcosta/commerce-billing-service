package com.github.rhafaelcosta.commerce.billing.application.invoice.query;

import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentSettingsOutput {

    private UUID id;
    private UUID creditCardId;
    private PaymentMethod method;

}