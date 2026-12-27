package com.dgop92.ledger_v1.domain.exception;

public final class TransactionNotFoundException extends DomainException {

  public TransactionNotFoundException(String transactionId) {
    super("TRANSACTION_NOT_FOUND", "Transaction not found: " + transactionId);
  }
}
