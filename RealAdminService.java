package com.monedero.digital.service.composite;

import com.monedero.digital.model.BankAccount;

import java.math.BigDecimal;

public class SingleAccount implements BankAccountComponent {

    private final BankAccount account;

    public SingleAccount(BankAccount account) {
        this.account = account;
    }

    @Override
    public BigDecimal getBalance() {
        return account.getBalance();
    }

    @Override
    public String getDetails() {
        return "Cuenta: " + account.getAccountNumber() + " | Saldo: " + account.getBalance();
    }
}