package com.aaz.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "expense_splits")
@Data
@NoArgsConstructor
public class ExpenseSplit {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "expense_id", nullable = false)
  private Expense expense;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "member_id", nullable = false)
  private Member member;

  @Column(nullable = false)
  private BigDecimal amount;

  // Enum for split type: EQUAL, CUSTOM_AMOUNT, CUSTOM_SHARE
  // For simplicity, we'll store the calculated amount directly, 
  // but keeping the type might be useful for UI to restore state.
  // Let's keep it simple for now and assume the service calculates the amount.
}
