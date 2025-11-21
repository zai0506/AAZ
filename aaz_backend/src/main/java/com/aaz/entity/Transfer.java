package com.aaz.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "transfers")
@Data
@NoArgsConstructor
public class Transfer {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "trip_id", nullable = false)
  private TripGroup tripGroup;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "from_member", nullable = false)
  private Member fromMember;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "to_member", nullable = false)
  private Member toMember;

  @NotNull
  private BigDecimal amount;
  
  @Size(max = 3)
  private String currency;
  
  @Column(name = "converted_amount")
  private BigDecimal convertedAmount;

  @Column(name = "transfer_date")
  private LocalDate transferDate;

  @Size(max = 200)
  private String notes;
}
