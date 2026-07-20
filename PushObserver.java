package com.monedero.digital.service.command;

import com.monedero.digital.dto.TransactionDTO;
import com.monedero.digital.model.Transaction;
import com.monedero.digital.service.TransactionService;

public class TransferCommand implements TransactionCommand {
    private final TransactionService transactionService;
    private final TransactionDTO dto;

    public TransferCommand(TransactionService transactionService, TransactionDTO dto) {
        this.transactionService = transactionService;
        this.dto = dto;
    }

    @Override
    public Transaction execute() {
        System.out.println("Ejecutando comando de transferencia...");
        return transactionService.sendTransaction(dto);
    }
}