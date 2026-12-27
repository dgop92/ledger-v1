package com.dgop92.ledger_v1.domain.transaction;

import java.util.Objects;

public record IdempotencyKey(String key, String operation, String payloadHash) {

  public IdempotencyKey {
    Objects.requireNonNull(key, "key must not be null");
    Objects.requireNonNull(operation, "operation must not be null");
    Objects.requireNonNull(payloadHash, "payloadHash must not be null");
  }

  public static IdempotencyKey forPost(String key, String payloadHash) {
    return new IdempotencyKey(key, "POST", payloadHash);
  }

  public static IdempotencyKey forReverse(String key, String payloadHash) {
    return new IdempotencyKey(key, "REVERSE", payloadHash);
  }
}
