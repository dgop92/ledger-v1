package com.dgop92.ledger_v1.domain.transaction;

// WHY: shares its values with AccountType.NormalBalance but is a separate concept, so the two
// are not merged.
public enum Direction {
  DEBIT,
  CREDIT
}
