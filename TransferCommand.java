package com.monedero.digital.service.adapter;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Simula el SDK / API oficial de BBVA.
 * Métodos distintos a los de BCP.
 */
public class BBVAApi {

    private final Map<String, BigDecimal> bbvaAccounts = new HashMap<>();

    public BBVAApi() {
        bbvaAccounts.put("987654321", new BigDecimal("500.00"));
        bbvaAccounts.put("222222222", new BigDecimal("880.00"));
    }

    // Método específico de BBVA
    public boolean validateAccountBBVA(String accountNumber) {
        return bbvaAccounts.containsKey(accountNumber);
    }

    // Método específico de BBVA
    public BigDecimal getBBVAAccountBalance(String accountNumber) {
        return bbvaAccounts.getOrDefault(accountNumber, BigDecimal.ZERO);
    }
}