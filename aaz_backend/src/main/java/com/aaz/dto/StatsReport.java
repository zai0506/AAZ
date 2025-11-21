package com.aaz.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class StatsReport {
    private BigDecimal totalExpense;
    private String currency;
    private List<CategoryStat> categoryStats;
    private List<MemberStat> memberStats;
    
    @Data
    public static class CategoryStat {
        private String category;
        private BigDecimal amount;
        private Double percentage;
    }
    
    @Data
    public static class MemberStat {
        private String memberName;
        private BigDecimal amount; // Total paid
        private Double percentage;
    }
}
