package com.dgop92.ledger_v1.application.usecase;

public record ReverseTransactionCommand(String originalTransactionId, String idempotencyKey) {}
