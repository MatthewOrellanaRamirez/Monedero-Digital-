package com.monedero.digital.service.decorator;

import com.monedero.digital.dto.TransactionDTO;
import org.springframework.stereotype.Component;

@Component
public class BasicTransactionProcessor implements TransactionProcessor {
    @Override
    public TransactionDTO process(TransactionDTO dto) {
        System.out.println("Procesando transacción base...");
        return dto; 
    }
}