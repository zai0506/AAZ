package com.aaz.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ExpenseRequest {
    @NotBlank
    private String title;
    
    private String category;
    
    @NotNull
    private BigDecimal amount;
    
    @NotBlank
    private String currency;
    
    @NotNull
    private Long paidByMemberId;
    
    @NotNull
    private LocalDate expenseDate;
    
    private String notes;
    
    private List<SplitRequest> splits;
}
