package com.aaz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aaz.dto.BalanceReport;
import com.aaz.service.BalanceService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/trips/{tripId}/reports")
public class ReportController {

    @Autowired
    private BalanceService balanceService;

    @GetMapping("/balance")
    public ResponseEntity<BalanceReport> getBalanceReport(@PathVariable Long tripId) {
        BalanceReport report = balanceService.getBalanceReport(tripId);
        return ResponseEntity.ok(report);
    }

    @Autowired
    private com.aaz.service.StatsService statsService;

    @GetMapping("/stats")
    public ResponseEntity<com.aaz.dto.StatsReport> getStatsReport(@PathVariable Long tripId) {
        com.aaz.dto.StatsReport report = statsService.getStatsReport(tripId);
        return ResponseEntity.ok(report);
    }
}
