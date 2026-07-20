package com.monedero.digital.service;

import com.monedero.digital.dto.BankAccountDTO;
import com.monedero.digital.dto.BankAccountResponseDTO;
import com.monedero.digital.model.Bank;
import com.monedero.digital.model.BankAccount;
import com.monedero.digital.repository.BankAccountRepository;
import com.monedero.digital.repository.BankRepository;
import com.monedero.digital.service.adapter.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BankService {

    private final BankRepository bankRepository;
    private final BankAccountRepository bankAccountRepository;

    // Registry de adapters por nombre de banco
    private final Map<String, BancoAdapter> adapterRegistry = new HashMap<>();

    public BankService(BankRepository bankRepository, BankAccountRepository bankAccountRepository) {
        this.bankRepository = bankRepository;
        this.bankAccountRepository = bankAccountRepository;

        // Registro de adapters (Adapter pattern en acción)
        adapterRegistry.put("BCP", new BancoBCPAdapter());
        adapterRegistry.put("BBVA", new BancoBBVAAdapter());
        adapterRegistry.put("Interbank", new BancoInterbankAdapter());
    }

    public List<Bank> listBanks() {
        return bankRepository.findAll();
    }

    public BankAccountResponseDTO linkAccount(BankAccountDTO dto) {
        Bank bank = bankRepository.findById(dto.getBankId())
                .orElseThrow(() -> new RuntimeException("Banco no encontrado"));

        BancoAdapter adapter = adapterRegistry.get(bank.getName());
        if (adapter == null) {
            throw new RuntimeException("No existe adapter para el banco: " + bank.getName());
        }

        // Usar el adapter para conectarse al banco
        if (!adapter.connectAccount(dto.getAccountNumber())) {
            throw new RuntimeException("La cuenta no pudo ser verificada por el banco");
        }

        // Consultar saldo real usando el adapter
        BigDecimal balance = adapter.consultBalance(dto.getAccountNumber());

        // Guardar en BD
        BankAccount account = new BankAccount(dto.getUserId(), bank, dto.getAccountNumber(), balance);
        BankAccount saved = bankAccountRepository.save(account);

        return new BankAccountResponseDTO(
                saved.getId(),
                saved.getBank().getName(),
                saved.getAccountNumber(),
                saved.getBalance()
        );
    }

    public List<BankAccountResponseDTO> listAccountsByUser(Long userId) {
        return bankAccountRepository.findByUserId(userId).stream()
                .map(a -> new BankAccountResponseDTO(
                        a.getId(),
                        a.getBank().getName(),
                        a.getAccountNumber(),
                        a.getBalance()))
                .collect(Collectors.toList());
    }

    /** Permite consultar saldo desde el banco en tiempo real */
    public BigDecimal refreshBalance(Long accountId) {
        BankAccount account = bankAccountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        BancoAdapter adapter = adapterRegistry.get(account.getBank().getName());
        BigDecimal current = adapter.consultBalance(account.getAccountNumber());
        account.setBalance(current);
        bankAccountRepository.save(account);
        return current;
    }
        // Método auxiliar para el Composite
    public List<BankAccount> getRawAccountsByUser(Long userId) {
        return bankAccountRepository.findByUserId(userId);
    }
}