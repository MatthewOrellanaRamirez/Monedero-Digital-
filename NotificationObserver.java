package com.monedero.digital.service.command;

import com.monedero.digital.model.Transaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionInvoker {
    
    public Transaction invokeCommand(TransactionCommand command) {
        // Aquí podríamos agregar lógica extra, como logs o validaciones previas
        return command.execute();
    }
}