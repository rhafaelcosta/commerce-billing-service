package com.github.rhafaelcosta.commerce.billing.domain.model.creditcard;

import com.github.rhafaelcosta.commerce.billing.domain.model.DomainException;

public class CreditCardNotFoundException extends DomainException {

    public CreditCardNotFoundException() {
    }

    public CreditCardNotFoundException(Throwable cause) {
        super(cause);
    }

    public CreditCardNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public CreditCardNotFoundException(String message) {
        super(message);
    }

}