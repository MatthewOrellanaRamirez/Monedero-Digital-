package com.monedero.digital.service.adapter;

import java.math.BigDecimal;

/**
 * Adapter para BBVA.
 */
public class BancoBBVAAdapter implements BancoAdapter {

    private final BBVAApi bbvaApi;

    public BancoBBVAAdapter() {
        this.bbvaApi = new BBVAApi();
    }

    @Override
    public boolean connectAccount(String accountNumber) {
        return bbvaApi.validateAccountBBVA(accountNumber);
    }

    @Override
    public BigDecimal consultBalance(String accountNumber) {
        return bbvaApi.getBBVAAccountBalance(accountNumber);
    }

    @Override
    public String getBankName() {
        return "BBVA";
    }
}