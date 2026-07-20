package com.monedero.digital.repository;

import com.monedero.digital.model.QRPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface QRPaymentRepository extends JpaRepository<QRPayment, Long> {
    Optional<QRPayment> findByQrCode(String qrCode);
}