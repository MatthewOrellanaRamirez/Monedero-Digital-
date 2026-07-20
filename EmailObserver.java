package com.monedero.digital.service.command;

import com.monedero.digital.model.Transaction;

public interface TransactionCommand {
    Transaction execute();
}