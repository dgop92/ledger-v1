package com.dgop92.ledger_v1.domain.exception;

public final class UnbalancedTransactionException extends DomainException {

  public UnbalancedTransactionException(long debitTotal, long creditTotal) {
    super(
        "UNBALANCED_TRANSACTION",
        "Debits (" + debitTotal + ") do not equal credits (" + creditTotal + ")");
  }
}
