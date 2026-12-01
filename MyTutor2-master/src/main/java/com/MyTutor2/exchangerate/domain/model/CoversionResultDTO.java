package com.MyTutor2.exchangerate.domain.model;

import java.math.BigDecimal;

public record CoversionResultDTO(String from, String to, BigDecimal amount, BigDecimal result) {

}
