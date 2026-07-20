package com.monedero.digital.service.factory;

import com.monedero.digital.model.QRPayment;

public interface QRFactory {
    QRPayment generateQR(Long userId, String amountStr);
}