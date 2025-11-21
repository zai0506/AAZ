package com.aaz.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SplitRequest {
    @NotNull
    private Long memberId;
    
    private BigDecimal amount; // Optional, calculated by backend if not provided (for Equal split)
    
    // We can add splitType here if needed
}
