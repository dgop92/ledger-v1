package com.dgop92.ledger_v1.adapters.rest.dto;

import java.math.BigDecimal;

public record JournalEntryRequest(
    String accountId, String direction, BigDecimal amountMinorUnits) {}
