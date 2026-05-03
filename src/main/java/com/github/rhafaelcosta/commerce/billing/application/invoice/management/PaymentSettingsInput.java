package com.github.rhafaelcosta.commerce.billing.application.invoice.management;

import com.github.rhafaelcosta.commerce.billing.domain.model.invoice.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentSettingsInput {

    private PaymentMethod method;
    private UUID creditCardId;

}