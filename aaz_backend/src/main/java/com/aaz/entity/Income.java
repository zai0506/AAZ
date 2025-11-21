package com.aaz.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "incomes")
@Data
@NoArgsConstructor
public class Income {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "trip_id", nullable = false)
  private TripGroup tripGroup;

  @NotBlank
  @Size(max = 200)
  private String title;

  @Size(max = 50)
  private String category;

  @NotNull
  private BigDecimal amount;

  @NotBlank
  @Size(max = 3)
  private String currency;
  
  @Column(name = "converted_amount")
  private BigDecimal convertedAmount;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "received_by", nullable = false)
  private Member receivedBy;

  @Column(name = "income_date")
  private LocalDate incomeDate;

  @Column(columnDefinition = "TEXT")
  private String notes;
}
