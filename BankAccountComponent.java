package com.monedero.digital.service.adapter;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Simula el SDK / API oficial de Interbank.
 */
public class InterbankApi {

    private final Map<String, BigDecimal> ibAccounts = new HashMap<>();

    public InterbankApi() {
        ibAccounts.put("555555555", new BigDecimal("3200.75"));
    }

    public String loginInterbank(String account) {
        return ibAccounts.containsKey(account) ? "IB_SESSION_ACTIVE" : null;
    }

    public String fetchBalanceInterbank(String account) {
        BigDecimal balance = ibAccounts.get(account);
        return balance == null ? "0.00" : balance.toPlainString();
    }
}