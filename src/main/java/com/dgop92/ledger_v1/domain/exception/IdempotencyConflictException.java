package com.dgop92.ledger_v1.domain.exception;

public final class IdempotencyConflictException extends DomainException {

  public IdempotencyConflictException(String key) {
    super("IDEMPOTENCY_CONFLICT", "Idempotency key conflict: " + key);
  }
}
