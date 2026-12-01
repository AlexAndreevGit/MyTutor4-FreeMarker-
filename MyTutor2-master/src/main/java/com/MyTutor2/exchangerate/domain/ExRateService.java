package com.MyTutor2.exchangerate.domain;


import com.MyTutor2.general.exception.ObjectNotFoundException;
import com.MyTutor2.exchangerate.domain.model.ExRatesDTO;

import java.math.BigDecimal;
import java.util.Optional;

//ExchangeRates_Step_5 define an interface with the needed abstract methods
public interface ExRateService {

    boolean hasInitialisedExRates();

    ExRatesDTO fetchExRates();

    void updateRates(ExRatesDTO exRatesDTO);

    Optional<BigDecimal> findExRate(String from, String to);

    BigDecimal convert(String from, String to, BigDecimal amount) throws ObjectNotFoundException;
}
