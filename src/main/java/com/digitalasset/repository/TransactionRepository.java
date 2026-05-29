package com.digitalasset.repository;

import com.digitalasset.dto.TransactionResponse;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class TransactionRepository {

    public TransactionResponse save(String fromWallet, String toWallet, double amount) {
        return new TransactionResponse(UUID.randomUUID().toString(), fromWallet, toWallet, amount, "COMPLETED");
    }
}
