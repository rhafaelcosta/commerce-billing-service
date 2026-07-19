package com.github.rhafaelcosta.commerce.billing.infrastructure.creditcard.fastpay;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class FastpayTokenizedCreditCardModel {

    private String tokenizedCard;
    private OffsetDateTime expiresAt;

}