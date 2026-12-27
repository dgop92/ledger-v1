package com.dgop92.ledger_v1.domain.port;

import com.dgop92.ledger_v1.domain.account.AccountId;
import com.dgop92.ledger_v1.domain.transaction.JournalEntry;
import java.util.List;

public interface JournalRepository {

  List<JournalEntry> findByAccountId(AccountId id);
}
