//ExchangeRates_Step_6 define a repository for the exchange rates
package com.MyTutor2.exchangerate.domain;


import com.MyTutor2.exchangerate.domain.model.ExRateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface ExRateRepository extends JpaRepository<ExRateEntity,Long> {

    Optional<ExRateEntity> findByCurrency(String currency);

}
