package com.digitalasset.dto;

public record TransactionRequest(String fromWallet, String toWallet, double amount) {
}
