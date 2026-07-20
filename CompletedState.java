package com.monedero.digital.service.decorator;

import com.monedero.digital.dto.TransactionDTO;
import org.springframework.context.annotation.Primary; // <-- Import nuevo
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@Primary
public class ServiceFeeDecorator implements TransactionProcessor {

    private final TransactionProcessor wrapped;

    public ServiceFeeDecorator(BasicTransactionProcessor basicProcessor) {
        this.wrapped = basicProcessor;
    }

    @Override
    public TransactionDTO process(TransactionDTO dto) {
        dto = wrapped.process(dto);

        BigDecimal fee = dto.getAmount().multiply(new BigDecimal("0.05"));
        BigDecimal newAmount = dto.getAmount().add(fee);
        
        System.out.println("Aplicando cargo por servicio del 5%. Nuevo monto: " + newAmount);
        
        dto.setAmount(newAmount);
        return dto;
    }
}