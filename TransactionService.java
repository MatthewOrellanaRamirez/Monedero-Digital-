package com.monedero.digital.service.factory;

import com.monedero.digital.model.QRPayment;
import org.springframework.stereotype.Component;

@Component
public class QRUserFactory implements QRFactory {
    @Override
    public QRPayment generateQR(Long userId, String amountStr) {
        QRPayment payment = new QRPayment();
        payment.setUserId(userId);
        payment.setAmount(new java.math.BigDecimal(amountStr));
        payment.setQrCode("USR-" + userId + "-" + System.currentTimeMillis());
        payment.setStatus("PENDING");
        return payment;
    }
}