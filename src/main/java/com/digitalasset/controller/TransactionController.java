package com.digitalasset.controller;

import com.digitalasset.dto.TransactionRequest;
import com.digitalasset.dto.TransactionResponse;
import com.digitalasset.service.TransactionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public TransactionResponse performTransaction(@RequestBody TransactionRequest request) {
        return transactionService.performTransaction(request.fromWallet(), request.toWallet(), request.amount());
    }
}
