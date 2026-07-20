package com.monedero.digital.service.adapter;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Simula el SDK / API oficial de BCP.
 * Tiene métodos con nombres y formatos DIFERENTES a BBVA / Interbank.
 */
public class BCPApi {

    private final Map<String, BigDecimal> bcpAccounts = new HashMap<>();

    public BCPApi() {
        bcpAccounts.put("123456789", new BigDecimal("1000.00"));
        bcpAccounts.put("111111111", new BigDecimal("250.50"));
    }

    // Método específico de BCP
    public String authenticateBCP(String account) {
        return bcpAccounts.containsKey(account) ? "BCP_OK" : "BCP_FAIL";
    }

    // Método específico de BCP
    public double retrieveBCPBalance(String account) {
        return bcpAccounts.getOrDefault(account, BigDecimal.ZERO).doubleValue();
    }
}