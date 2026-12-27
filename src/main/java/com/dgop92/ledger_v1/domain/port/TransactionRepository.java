package com.dgop92.ledger_v1.domain.port;

import com.dgop92.ledger_v1.domain.account.AccountId;
import com.dgop92.ledger_v1.domain.transaction.IdempotencyKey;
import com.dgop92.ledger_v1.domain.transaction.Transaction;
import com.dgop92.ledger_v1.domain.transaction.TransactionId;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository {

  // WHY: callers must be able to retry safely: a replay with the same key and payload returns
  // the original persisted Transaction instead of inserting a duplicate.
  Transaction append(Transaction transaction, IdempotencyKey idempotencyKey);

  Optional<Transaction> findById(TransactionId id);

  List<Transaction> findByAccountId(AccountId id);
}
