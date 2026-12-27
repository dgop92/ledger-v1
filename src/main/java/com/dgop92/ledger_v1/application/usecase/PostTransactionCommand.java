package com.dgop92.ledger_v1.application.usecase;

import java.math.BigDecimal;
import java.util.List;

public record PostTransactionCommand(List<EntryInput> entries, String idempotencyKey) {

  public record EntryInput(String accountId, String direction, BigDecimal amountMinorUnits) {}
}
