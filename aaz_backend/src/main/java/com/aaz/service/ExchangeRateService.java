package com.aaz.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aaz.entity.ExchangeRate;
import com.aaz.entity.TripGroup;
import com.aaz.repository.ExchangeRateRepository;

@Service
public class ExchangeRateService {

  @Autowired
  private ExchangeRateRepository exchangeRateRepository;

  public BigDecimal convert(BigDecimal amount, String fromCurrency, TripGroup tripGroup) {
    String toCurrency = tripGroup.getBaseCurrency();
    
    if (fromCurrency.equals(toCurrency)) {
      return amount;
    }

    // 1. Check for manual rate in DB
    Optional<ExchangeRate> manualRate = exchangeRateRepository.findByTripGroupIdAndFromCurrencyAndToCurrency(
        tripGroup.getId(), fromCurrency, toCurrency);

    if (manualRate.isPresent()) {
      return amount.multiply(manualRate.get().getRate()).setScale(2, RoundingMode.HALF_UP);
    }

    // 2. If no manual rate, use a default hardcoded rate or fetch from external API (Future)
    // For MVP, let's assume 1:1 if not found, or throw exception? 
    // Let's default to 1 and log warning for now, or better, create a default rate.
    // In a real app, we would call an external API here.
    
    // Mock rates for demo
    BigDecimal rate = BigDecimal.ONE;
    if (fromCurrency.equals("USD") && toCurrency.equals("TWD")) rate = new BigDecimal("32.0");
    else if (fromCurrency.equals("JPY") && toCurrency.equals("TWD")) rate = new BigDecimal("0.21");
    else if (fromCurrency.equals("EUR") && toCurrency.equals("TWD")) rate = new BigDecimal("34.5");
    else if (fromCurrency.equals("TWD") && toCurrency.equals("USD")) rate = new BigDecimal("0.03125");
    
    return amount.multiply(rate).setScale(2, RoundingMode.HALF_UP);
  }
  
  public BigDecimal getRate(String fromCurrency, String toCurrency, Long tripId) {
      if (fromCurrency.equals(toCurrency)) return BigDecimal.ONE;
      
      Optional<ExchangeRate> manualRate = exchangeRateRepository.findByTripGroupIdAndFromCurrencyAndToCurrency(
              tripId, fromCurrency, toCurrency);
      
      if (manualRate.isPresent()) {
          return manualRate.get().getRate();
      }
      
      // Mock rates
      if (fromCurrency.equals("USD") && toCurrency.equals("TWD")) return new BigDecimal("32.0");
      if (fromCurrency.equals("JPY") && toCurrency.equals("TWD")) return new BigDecimal("0.21");
      if (fromCurrency.equals("EUR") && toCurrency.equals("TWD")) return new BigDecimal("34.5");
      
      return BigDecimal.ONE;
  }
}
