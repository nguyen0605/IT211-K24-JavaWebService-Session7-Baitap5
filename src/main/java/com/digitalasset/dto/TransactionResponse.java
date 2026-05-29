package com.digitalasset.dto;

public record TransactionResponse(String transactionId, String fromWallet, String toWallet, double amount, String status) {
}
