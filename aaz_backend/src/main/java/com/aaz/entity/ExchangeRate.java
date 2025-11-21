package com.aaz.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "exchange_rates")
@Data
@NoArgsConstructor
public class ExchangeRate {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "trip_id", nullable = false)
  private TripGroup tripGroup;

  @NotBlank
  @Size(max = 3)
  @Column(name = "from_currency")
  private String fromCurrency;

  @NotBlank
  @Size(max = 3)
  @Column(name = "to_currency")
  private String toCurrency;

  @NotNull
  @Column(precision = 12, scale = 6)
  private BigDecimal rate;
  
  @Column(name = "is_manual")
  private Boolean isManual = false;
}
