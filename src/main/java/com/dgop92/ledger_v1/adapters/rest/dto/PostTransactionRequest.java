package com.dgop92.ledger_v1.adapters.rest.dto;

import java.util.List;

public record PostTransactionRequest(List<JournalEntryRequest> entries) {}
