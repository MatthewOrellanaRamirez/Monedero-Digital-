package com.monedero.digital.service.factory;

import com.monedero.digital.model.QRPayment;
import org.springframework.stereotype.Component;

@Component
public class QRMerchantFactory implements QRFactory {
    @Override
    public QRPayment generateQR(Long merchantId, String amountStr) {
        QRPayment payment = new QRPayment();
        payment.setUserId(merchantId);
        payment.setAmount(new java.math.BigDecimal(amountStr));
        payment.setQrCode("MER-" + merchantId + "-" + System.currentTimeMillis());
        payment.setStatus("PENDING");
        return payment;
    }
}