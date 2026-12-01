package com.MyTutor2.exchangerate.domain.model;

import java.math.BigDecimal;
import java.util.Map;


//ExchangeRates_Step_3
public record ExRatesDTO(String base, Map<String, BigDecimal> rates) {

}
