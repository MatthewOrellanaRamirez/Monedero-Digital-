package com.monedero.digital.service.adapter;

import java.math.BigDecimal;

/**
 * Adapter para BCP.
 */
public class BancoBCPAdapter implements BancoAdapter {

    private final BCPApi bcpApi;

    public BancoBCPAdapter() {
        this.bcpApi = new BCPApi();
    }

    @Override
    public boolean connectAccount(String accountNumber) {
        return "BCP_OK".equals(bcpApi.authenticateBCP(accountNumber));
    }

    @Override
    public BigDecimal consultBalance(String accountNumber) {
        double balance = bcpApi.retrieveBCPBalance(accountNumber);
        return BigDecimal.valueOf(balance);
    }

    @Override
    public String getBankName() {
        return "BCP";
    }
}