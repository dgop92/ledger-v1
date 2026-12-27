package com.dgop92.ledger_v1.domain.exception;

public final class UnknownAccountException extends DomainException {

  public UnknownAccountException(String detail) {
    super("UNKNOWN_ACCOUNT", "Unknown account: " + detail);
  }
}
