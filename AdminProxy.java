package com.monedero.digital.service.composite;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class AccountGroup implements BankAccountComponent {

    private final List<BankAccountComponent> accounts = new ArrayList<>();

    public void addAccount(BankAccountComponent account) {
        accounts.add(account);
    }

    @Override
    public BigDecimal getBalance() {
        // Suma el saldo de todas las cuentas hijas
        return accounts.stream()
                .map(BankAccountComponent::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public String getDetails() {
        StringBuilder sb = new StringBuilder("Grupo de Cuentas:\n");
        for (BankAccountComponent acc : accounts) {
            sb.append(" - ").append(acc.getDetails()).append("\n");
        }
        sb.append("Saldo Total: ").append(getBalance());
        return sb.toString();
    }
}