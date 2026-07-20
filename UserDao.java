package com.monedero.digital.controller;

import com.monedero.digital.model.AuditLog;
import com.monedero.digital.model.Report;
import com.monedero.digital.service.proxy.AdminService;
import com.monedero.digital.service.AdminFacade;
import org.springframework.beans.factory.annotation.Qualifier; // <-- Import nuevo
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminProxy; 
    private final AdminFacade adminFacade;

    // Añadimos @Qualifier para forzar a Spring a usar el Proxy
    public AdminController(@Qualifier("adminProxy") AdminService adminProxy, AdminFacade adminFacade) {
        this.adminProxy = adminProxy;
        this.adminFacade = adminFacade;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard(@RequestParam(defaultValue = "1") Long requesterId) {
        return ResponseEntity.ok(adminProxy.getDashboardData(requesterId));
    }

    @PostMapping("/reports")
    public ResponseEntity<Report> createReport() {
        return ResponseEntity.ok(adminFacade.generateFinancialReport());
    }

    @GetMapping("/reports")
    public ResponseEntity<List<Report>> listReports() {
        return ResponseEntity.ok(adminFacade.getAllReports());
    }

    @GetMapping("/audit")
    public ResponseEntity<List<AuditLog>> getAuditLogs() {
        return ResponseEntity.ok(adminFacade.getAuditLogs());
    }
}