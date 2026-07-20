package com.monedero.digital.repository;

import com.monedero.digital.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findBySenderIdOrReceiverIdOrderByTransactionDateDesc(Long senderId, Long receiverId);
}
