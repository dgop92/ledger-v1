package com.dgop92.ledger_v1.domain.exception;

public final class InvalidAccountTypeException extends DomainException {

  public InvalidAccountTypeException(String invalidValue) {
    super("INVALID_ACCOUNT_TYPE", "Invalid account type: " + invalidValue);
  }
}
