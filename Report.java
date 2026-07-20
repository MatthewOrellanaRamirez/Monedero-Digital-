package com.monedero.digital.dto;

import java.math.BigDecimal;

public class QRRequestDTO {
    private Long userId;
    private BigDecimal amount;
    private String type; // "USER" o "MERCHANT"

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}