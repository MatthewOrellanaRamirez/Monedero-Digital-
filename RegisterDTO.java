package com.monedero.digital.controller;

import com.monedero.digital.dto.TransactionDTO;
import com.monedero.digital.model.Transaction;
import com.monedero.digital.service.TransactionService;
import com.monedero.digital.service.command.TransferCommand;
import com.monedero.digital.service.command.TransactionInvoker;
import com.monedero.digital.service.decorator.TransactionProcessor;
import org.springframework.beans.factory.annotation.Qualifier; // <-- Import nuevo
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transaction")
@CrossOrigin(origins = "*")
public class TransactionController {

    private final TransactionService transactionService;
    private final TransactionInvoker invoker;
    private final TransactionProcessor processor;

    // Añadimos @Qualifier para forzar a Spring a usar el Decorator
    public TransactionController(TransactionService transactionService, 
                                 TransactionInvoker invoker, 
                                 @Qualifier("serviceFeeDecorator") TransactionProcessor processor) {
        this.transactionService = transactionService;
        this.invoker = invoker;
        this.processor = processor;
    }

    @PostMapping("/send")
    public ResponseEntity<Transaction> send(@RequestBody TransactionDTO dto) {
        dto = processor.process(dto);
        TransferCommand command = new TransferCommand(transactionService, dto);
        Transaction result = invoker.invokeCommand(command);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<List<Transaction>> history(@PathVariable Long userId) {
        return ResponseEntity.ok(transactionService.getHistory(userId));
    }

    @PostMapping("/duplicate/{transactionId}")
    public ResponseEntity<Transaction> duplicate(@PathVariable Long transactionId) {
        return ResponseEntity.ok(transactionService.duplicateTransaction(transactionId));
    }
}