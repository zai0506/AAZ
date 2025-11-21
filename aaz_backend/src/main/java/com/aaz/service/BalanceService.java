package com.aaz.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.Data;

import com.aaz.dto.BalanceReport;
import com.aaz.entity.Expense;
import com.aaz.entity.ExpenseSplit;
import com.aaz.entity.Member;
import com.aaz.entity.TripGroup;
import com.aaz.repository.ExpenseRepository;
import com.aaz.repository.MemberRepository;
import com.aaz.repository.TripGroupRepository;

@Service
public class BalanceService {

    @Autowired
    private ExpenseRepository expenseRepository;
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Autowired
    private TripGroupRepository tripGroupRepository;

    public BalanceReport getBalanceReport(Long tripId) {
        TripGroup group = tripGroupRepository.findById(tripId).orElseThrow();
        List<Member> members = memberRepository.findByTripGroupId(tripId);
        List<Expense> expenses = expenseRepository.findByTripGroupId(tripId);
        
        // 1. Calculate Net Balance for each member
        Map<Long, BigDecimal> balances = new HashMap<>();
        for (Member m : members) {
            balances.put(m.getId(), BigDecimal.ZERO);
        }
        
        for (Expense expense : expenses) {
            // Payer gets +amount (converted to base currency)
            BigDecimal amount = expense.getConvertedAmount();
            if (amount == null) amount = expense.getAmount(); // Fallback
            
            balances.merge(expense.getPaidBy().getId(), amount, BigDecimal::add);
            
            // Splitters get -amount
            if (expense.getSplits() != null && !expense.getSplits().isEmpty()) {
                for (ExpenseSplit split : expense.getSplits()) {
                    // Convert split amount to base currency if needed? 
                    // Assuming split amount is already proportional to convertedAmount or we need to calculate share
                    // For MVP, let's assume split amount is in original currency, so we need to convert it too
                    
                    BigDecimal splitAmount = split.getAmount();
                    // Simple ratio conversion
                    if (expense.getAmount().compareTo(BigDecimal.ZERO) != 0) {
                        BigDecimal ratio = splitAmount.divide(expense.getAmount(), 10, RoundingMode.HALF_UP);
                        BigDecimal convertedSplitAmount = amount.multiply(ratio).setScale(2, RoundingMode.HALF_UP);
                        balances.merge(split.getMember().getId(), convertedSplitAmount.negate(), BigDecimal::add);
                    }
                }
            } else {
                // Default equal split
                BigDecimal splitAmount = amount.divide(BigDecimal.valueOf(members.size()), 2, RoundingMode.HALF_UP);
                for (Member m : members) {
                    balances.merge(m.getId(), splitAmount.negate(), BigDecimal::add);
                }
            }
        }
        
        // 2. Prepare Report Data
        BalanceReport report = new BalanceReport();
        List<BalanceReport.MemberBalance> memberBalances = new ArrayList<>();
        
        for (Member m : members) {
            BalanceReport.MemberBalance mb = new BalanceReport.MemberBalance();
            mb.setMemberId(m.getId());
            mb.setMemberName(m.getDisplayName());
            mb.setBalance(balances.get(m.getId()));
            memberBalances.add(mb);
        }
        report.setMemberBalances(memberBalances);
        
        // 3. Calculate Minimum Transactions (Greedy Algorithm)
        List<BalanceReport.Debt> debts = calculateDebts(balances, members, group.getBaseCurrency());
        report.setSuggestedDebts(debts);
        
        return report;
    }
    
    private List<BalanceReport.Debt> calculateDebts(Map<Long, BigDecimal> balances, List<Member> members, String currency) {
        List<BalanceReport.Debt> debts = new ArrayList<>();
        
        // Separate into debtors and creditors
        List<MemberAmount> debtors = new ArrayList<>();
        List<MemberAmount> creditors = new ArrayList<>();
        
        for (Map.Entry<Long, BigDecimal> entry : balances.entrySet()) {
            BigDecimal amount = entry.getValue();
            if (amount.compareTo(BigDecimal.ZERO) < 0) {
                debtors.add(new MemberAmount(entry.getKey(), amount));
            } else if (amount.compareTo(BigDecimal.ZERO) > 0) {
                creditors.add(new MemberAmount(entry.getKey(), amount));
            }
        }
        
        // Sort by amount magnitude (optional, but helps greedy)
        debtors.sort(Comparator.comparing(MemberAmount::getAmount)); // Ascending (most negative first)
        creditors.sort(Comparator.comparing(MemberAmount::getAmount).reversed()); // Descending (most positive first)
        
        int i = 0; // debtor index
        int j = 0; // creditor index
        
        while (i < debtors.size() && j < creditors.size()) {
            MemberAmount debtor = debtors.get(i);
            MemberAmount creditor = creditors.get(j);
            
            BigDecimal debt = debtor.getAmount().abs();
            BigDecimal credit = creditor.getAmount();
            
            BigDecimal settleAmount = debt.min(credit);
            
            // Create Debt Record
            BalanceReport.Debt debtRecord = new BalanceReport.Debt();
            debtRecord.setFromMemberId(debtor.getId());
            debtRecord.setFromMemberName(getMemberName(members, debtor.getId()));
            debtRecord.setToMemberId(creditor.getId());
            debtRecord.setToMemberName(getMemberName(members, creditor.getId()));
            debtRecord.setAmount(settleAmount);
            debtRecord.setCurrency(currency);
            debts.add(debtRecord);
            
            // Update remaining amounts
            debtor.setAmount(debtor.getAmount().add(settleAmount));
            creditor.setAmount(creditor.getAmount().subtract(settleAmount));
            
            if (debtor.getAmount().abs().compareTo(new BigDecimal("0.01")) < 0) i++;
            if (creditor.getAmount().abs().compareTo(new BigDecimal("0.01")) < 0) j++;
        }
        
        return debts;
    }
    
    private String getMemberName(List<Member> members, Long id) {
        return members.stream().filter(m -> m.getId().equals(id)).findFirst().map(Member::getDisplayName).orElse("Unknown");
    }
    
    @Data
    private static class MemberAmount {
        private Long id;
        private BigDecimal amount;
        public MemberAmount(Long id, BigDecimal amount) { this.id = id; this.amount = amount; }
    }
}
