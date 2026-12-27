package com.dgop92.ledger_v1.domain.exception;

public final class AlreadyReversedException extends DomainException {

  public AlreadyReversedException(String transactionId) {
    super("ALREADY_REVERSED", "Transaction already reversed: " + transactionId);
  }
}
