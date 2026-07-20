package com.monedero.digital.dto;

import java.math.BigDecimal;

public class BankAccountResponseDTO {
    private Long id;
    private String bankName;
    private String accountNumber;
    private BigDecimal balance;

    public BankAccountResponseDTO(Long id, String bankName, String accountNumber, BigDecimal balance) {
        this.id = id;
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public Long getId() { return id; }
    public String getBankName() { return bankName; }
    public String getAccountNumber() { return accountNumber; }
    public BigDecimal getBalance() { return balance; }
}