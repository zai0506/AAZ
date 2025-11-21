package com.aaz.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aaz.entity.ExchangeRate;

@Repository
public interface ExchangeRateRepository extends JpaRepository<ExchangeRate, Long> {
  Optional<ExchangeRate> findByTripGroupIdAndFromCurrencyAndToCurrency(Long tripGroupId, String fromCurrency, String toCurrency);
}
