package com.monedero.digital.service.composite;

import java.math.BigDecimal;

public interface BankAccountComponent {
    BigDecimal getBalance();
    String getDetails();
}