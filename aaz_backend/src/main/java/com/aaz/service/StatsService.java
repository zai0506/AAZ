package com.aaz.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aaz.dto.StatsReport;
import com.aaz.entity.Expense;
import com.aaz.entity.TripGroup;
import com.aaz.repository.ExpenseRepository;
import com.aaz.repository.TripGroupRepository;

@Service
public class StatsService {

    @Autowired
    private ExpenseRepository expenseRepository;
    
    @Autowired
    private TripGroupRepository tripGroupRepository;

    public StatsReport getStatsReport(Long tripId) {
        TripGroup group = tripGroupRepository.findById(tripId).orElseThrow();
        List<Expense> expenses = expenseRepository.findByTripGroupId(tripId);
        
        BigDecimal totalExpense = BigDecimal.ZERO;
        Map<String, BigDecimal> categoryMap = new HashMap<>();
        Map<String, BigDecimal> memberMap = new HashMap<>();
        
        for (Expense expense : expenses) {
            BigDecimal amount = expense.getConvertedAmount();
            if (amount == null) amount = expense.getAmount();
            
            totalExpense = totalExpense.add(amount);
            
            // Category Stats
            String category = expense.getCategory() != null ? expense.getCategory() : "OTHER";
            categoryMap.merge(category, amount, BigDecimal::add);
            
            // Member Stats (Who paid)
            String memberName = expense.getPaidBy().getDisplayName();
            memberMap.merge(memberName, amount, BigDecimal::add);
        }
        
        StatsReport report = new StatsReport();
        report.setTotalExpense(totalExpense);
        report.setCurrency(group.getBaseCurrency());
        
        // Process Category Stats
        List<StatsReport.CategoryStat> categoryStats = new ArrayList<>();
        for (Map.Entry<String, BigDecimal> entry : categoryMap.entrySet()) {
            StatsReport.CategoryStat stat = new StatsReport.CategoryStat();
            stat.setCategory(entry.getKey());
            stat.setAmount(entry.getValue());
            if (totalExpense.compareTo(BigDecimal.ZERO) > 0) {
                stat.setPercentage(entry.getValue().divide(totalExpense, 4, RoundingMode.HALF_UP).doubleValue() * 100);
            } else {
                stat.setPercentage(0.0);
            }
            categoryStats.add(stat);
        }
        report.setCategoryStats(categoryStats);
        
        // Process Member Stats
        List<StatsReport.MemberStat> memberStats = new ArrayList<>();
        for (Map.Entry<String, BigDecimal> entry : memberMap.entrySet()) {
            StatsReport.MemberStat stat = new StatsReport.MemberStat();
            stat.setMemberName(entry.getKey());
            stat.setAmount(entry.getValue());
            if (totalExpense.compareTo(BigDecimal.ZERO) > 0) {
                stat.setPercentage(entry.getValue().divide(totalExpense, 4, RoundingMode.HALF_UP).doubleValue() * 100);
            } else {
                stat.setPercentage(0.0);
            }
            memberStats.add(stat);
        }
        report.setMemberStats(memberStats);
        
        return report;
    }
}
