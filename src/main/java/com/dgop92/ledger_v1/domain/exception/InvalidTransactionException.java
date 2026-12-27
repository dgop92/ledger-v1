package com.dgop92.ledger_v1.domain.exception;

public final class InvalidTransactionException extends DomainException {

  public InvalidTransactionException(String reason) {
    super("INVALID_TRANSACTION", "Invalid transaction: " + reason);
  }
}
