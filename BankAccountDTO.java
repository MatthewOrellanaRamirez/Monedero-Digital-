package com.monedero.digital.controller;

import com.monedero.digital.dto.BankAccountDTO;
import com.monedero.digital.dto.BankAccountResponseDTO;
import com.monedero.digital.model.Bank;
import com.monedero.digital.model.BankAccount;
import com.monedero.digital.service.BankService;
import com.monedero.digital.service.composite.AccountGroup;
import com.monedero.digital.service.composite.BankAccountComponent;
import com.monedero.digital.service.composite.SingleAccount;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/banks")
@CrossOrigin(origins = "*")
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping
    public ResponseEntity<List<Bank>> listBanks() {
        return ResponseEntity.ok(bankService.listBanks());
    }

    @PostMapping("/link")
    public ResponseEntity<BankAccountResponseDTO> linkAccount(@RequestBody BankAccountDTO dto) {
        return ResponseEntity.ok(bankService.linkAccount(dto));
    }

    @GetMapping("/accounts/{userId}")
    public ResponseEntity<List<BankAccountResponseDTO>> listAccounts(@PathVariable Long userId) {
        return ResponseEntity.ok(bankService.listAccountsByUser(userId));
    }

    // PATRÓN COMPOSITE EN ACCIÓN
    @GetMapping("/accounts/{userId}/total-balance")
    public ResponseEntity<Map<String, Object>> getTotalBalance(@PathVariable Long userId) {
        List<BankAccount> accounts = bankService.getRawAccountsByUser(userId);
        
        AccountGroup group = new AccountGroup();
        for (BankAccount acc : accounts) {
            group.addAccount(new SingleAccount(acc)); // Envolver cada cuenta
        }

        // Calculamos el total usando el Composite
        BigDecimal total = group.getBalance();

        return ResponseEntity.ok(Map.of(
            "totalBalance", total,
            "details", group.getDetails()
        ));
    }
}