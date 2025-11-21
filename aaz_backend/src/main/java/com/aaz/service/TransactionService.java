package com.aaz.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aaz.dto.ExpenseRequest;
import com.aaz.dto.SplitRequest;
import com.aaz.dto.TransactionResponse;
import com.aaz.entity.Expense;
import com.aaz.entity.ExpenseSplit;
import com.aaz.entity.Member;
import com.aaz.entity.TripGroup;
import com.aaz.exception.ResourceNotFoundException;
import com.aaz.repository.ExpenseRepository;
import com.aaz.repository.MemberRepository;
import com.aaz.repository.TripGroupRepository;

@Service
public class TransactionService {

  @Autowired
  private ExpenseRepository expenseRepository;

  @Autowired
  private TripGroupRepository tripGroupRepository;

  @Autowired
  private MemberRepository memberRepository;

  @Autowired
  private ExchangeRateService exchangeRateService;

  @Transactional
  public TransactionResponse addExpense(Long tripId, ExpenseRequest request) {
    TripGroup group = tripGroupRepository.findById(tripId)
        .orElseThrow(() -> new ResourceNotFoundException("TripGroup not found"));

    Member payer = memberRepository.findById(request.getPaidByMemberId())
        .orElseThrow(() -> new ResourceNotFoundException("Payer not found"));

    Expense expense = new Expense();
    expense.setTripGroup(group);
    expense.setTitle(request.getTitle());
    expense.setCategory(request.getCategory());
    expense.setAmount(request.getAmount());
    expense.setCurrency(request.getCurrency());
    expense.setPaidBy(payer);
    expense.setExpenseDate(request.getExpenseDate());
    expense.setNotes(request.getNotes());

    // Convert amount
    BigDecimal convertedAmount = exchangeRateService.convert(request.getAmount(), request.getCurrency(), group);
    expense.setConvertedAmount(convertedAmount);

    // Handle Splits
    // If splits are provided, use them. If not, assume equal split among all members?
    // For now, let's assume splits are passed from frontend.
    if (request.getSplits() != null && !request.getSplits().isEmpty()) {
        // Validate total split amount matches expense amount? 
        // Or if it's equal split, we calculate here.
        // Let's assume frontend sends calculated amounts or we calculate if amount is null.
        
        BigDecimal totalSplitAmount = BigDecimal.ZERO;
        List<ExpenseSplit> expenseSplits = new ArrayList<>();
        
        for (SplitRequest splitReq : request.getSplits()) {
            Member member = memberRepository.findById(splitReq.getMemberId())
                    .orElseThrow(() -> new ResourceNotFoundException("Member not found"));
            
            ExpenseSplit split = new ExpenseSplit();
            split.setExpense(expense);
            split.setMember(member);
            split.setAmount(splitReq.getAmount()); // Assume frontend calculates for now
            
            expenseSplits.add(split);
            totalSplitAmount = totalSplitAmount.add(splitReq.getAmount());
        }
        
        // Simple validation (allow small rounding diff)
        // if (totalSplitAmount.compareTo(request.getAmount()) != 0) ...
        
        expense.setSplits(expenseSplits);
    }

    Expense savedExpense = expenseRepository.save(expense);
    return convertToDto(savedExpense);
  }

  public List<TransactionResponse> getTransactions(Long tripId) {
      // Fetch Expenses, Incomes, Transfers and merge/sort them
      // For Batch 4, let's just return Expenses
      List<Expense> expenses = expenseRepository.findByTripGroupId(tripId);
      
      return expenses.stream()
              .map(this::convertToDto)
              .sorted(Comparator.comparing(TransactionResponse::getDate).reversed())
              .collect(Collectors.toList());
  }

  private TransactionResponse convertToDto(Expense expense) {
      TransactionResponse dto = new TransactionResponse();
      dto.setId(expense.getId());
      dto.setType("EXPENSE");
      dto.setTitle(expense.getTitle());
      dto.setAmount(expense.getAmount());
      dto.setCurrency(expense.getCurrency());
      dto.setConvertedAmount(expense.getConvertedAmount());
      dto.setDate(expense.getExpenseDate());
      dto.setPayerName(expense.getPaidBy().getDisplayName());
      dto.setCategory(expense.getCategory());
      return dto;
  }
}
