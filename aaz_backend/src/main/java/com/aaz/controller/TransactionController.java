package com.aaz.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aaz.dto.ExpenseRequest;
import com.aaz.dto.TransactionResponse;
import com.aaz.service.TransactionService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/trips/{tripId}")
public class TransactionController {

  @Autowired
  private TransactionService transactionService;

  @PostMapping("/expenses")
  public ResponseEntity<TransactionResponse> addExpense(@PathVariable Long tripId, @Valid @RequestBody ExpenseRequest request) {
    TransactionResponse response = transactionService.addExpense(tripId, request);
    return ResponseEntity.ok(response);
  }

  @GetMapping("/transactions")
  public ResponseEntity<List<TransactionResponse>> getTransactions(@PathVariable Long tripId) {
    List<TransactionResponse> response = transactionService.getTransactions(tripId);
    return ResponseEntity.ok(response);
  }
}
