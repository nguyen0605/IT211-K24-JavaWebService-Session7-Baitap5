package com.digitalasset.service;

import com.digitalasset.dto.TransactionResponse;
import com.digitalasset.repository.TransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public TransactionResponse performTransaction(String fromWallet, String toWallet, double amount) {
        return transactionRepository.save(fromWallet, toWallet, amount);
    }
}
