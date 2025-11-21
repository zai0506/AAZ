package com.aaz.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

@Data
public class BalanceReport {
    private List<MemberBalance> memberBalances;
    private List<Debt> suggestedDebts;
    
    @Data
    public static class MemberBalance {
        private Long memberId;
        private String memberName;
        private BigDecimal balance; // Positive = Receive, Negative = Pay
    }
    
    @Data
    public static class Debt {
        private Long fromMemberId;
        private String fromMemberName;
        private Long toMemberId;
        private String toMemberName;
        private BigDecimal amount;
        private String currency;
    }
}
