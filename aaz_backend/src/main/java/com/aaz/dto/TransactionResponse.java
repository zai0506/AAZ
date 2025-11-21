package com.aaz.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;

@Data
public class TransactionResponse {
    private Long id;
    private String type; // EXPENSE, INCOME, TRANSFER
    private String title;
    private BigDecimal amount;
    private String currency;
    private BigDecimal convertedAmount;
    private LocalDate date;
    private String payerName; // or sender
    private String payeeName; // or receiver
    private String category;
}
