package com.github.rhafaelcosta.commerce.billing.infrastructure.persistence.creditcard;

import com.github.rhafaelcosta.commerce.billing.application.creditcard.query.CreditCardOutput;
import com.github.rhafaelcosta.commerce.billing.application.creditcard.query.CreditCardQueryService;
import com.github.rhafaelcosta.commerce.billing.application.utility.Mapper;
import com.github.rhafaelcosta.commerce.billing.domain.model.creditcard.CreditCardNotFoundException;
import com.github.rhafaelcosta.commerce.billing.domain.model.creditcard.CreditCardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CreditCardQueryServiceImpl implements CreditCardQueryService {

    private final Mapper mapper;
    private final CreditCardRepository creditCardRepository;

    @Override
    public CreditCardOutput findOne(UUID customerId, UUID creditCardId) {
        return creditCardRepository.findByCustomerIdAndId(customerId, creditCardId)
                .map(c-> mapper.convert(c, CreditCardOutput.class))
                .orElseThrow(CreditCardNotFoundException::new);
    }

    @Override
    public List<CreditCardOutput> findByCustomer(UUID customerId) {
        return creditCardRepository.findAllByCustomerId(customerId)
                .stream().map(c-> mapper.convert(c, CreditCardOutput.class))
                .toList();
    }

}