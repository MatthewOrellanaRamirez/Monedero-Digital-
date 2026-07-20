package com.monedero.digital.service;

import com.monedero.digital.model.AuditLog;
import com.monedero.digital.model.Report;
import com.monedero.digital.model.Transaction;
import com.monedero.digital.model.User;
import com.monedero.digital.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminFacade {

    private final UserRepository userRepository;
    private final TransactionService transactionService;
    private final ReportService reportService;

    public AdminFacade(UserRepository userRepository, TransactionService transactionService, ReportService reportService) {
        this.userRepository = userRepository;
        this.transactionService = transactionService;
        this.reportService = reportService;
    }

    public Map<String, Object> getDashboardData() {
        Map<String, Object> dashboard = new HashMap<>();

        List<User> users = userRepository.findAll();
        dashboard.put("totalUsers", users.size());

        List<Transaction> transactions = transactionService.getAllTransactions();
        dashboard.put("totalTransactions", transactions.size());

        double totalVolume = transactions.stream()
                .mapToDouble(t -> t.getAmount().doubleValue())
                .sum();
        dashboard.put("totalTransactionVolume", totalVolume);

        dashboard.put("recentTransactions", transactions.stream().limit(5).toList());

        reportService.logAction("Administrador consultó el dashboard", 1L);

        return dashboard;
    }

    public Report generateFinancialReport() {
        Report report = reportService.createReport("Reporte Financiero General");
        reportService.logAction("Generación de reporte financiero", 1L);
        return report;
    }

    public List<Report> getAllReports() {
        return reportService.getAllReports();
    }

    public List<AuditLog> getAuditLogs() {
        return reportService.getAllAuditLogs();
    }
}