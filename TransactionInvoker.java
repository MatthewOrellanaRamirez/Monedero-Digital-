package com.monedero.digital.service.adapter;

import java.math.BigDecimal;

/**
 * Adapter para Interbank.
 */
public class BancoInterbankAdapter implements BancoAdapter {

    private final InterbankApi interbankApi;

    public BancoInterbankAdapter() {
        this.interbankApi = new InterbankApi();
    }

    @Override
    public boolean connectAccount(String accountNumber) {
        return interbankApi.loginInterbank(accountNumber) != null;
    }

    @Override
    public BigDecimal consultBalance(String accountNumber) {
        String balanceStr = interbankApi.fetchBalanceInterbank(accountNumber);
        return new BigDecimal(balanceStr);
    }

    @Override
    public String getBankName() {
        return "Interbank";
    }
}