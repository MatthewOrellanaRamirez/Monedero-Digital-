package com.monedero.digital.service.decorator;

import com.monedero.digital.dto.TransactionDTO;

public interface TransactionProcessor {
    TransactionDTO process(TransactionDTO dto);
}