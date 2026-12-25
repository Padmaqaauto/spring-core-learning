package se.lexicon.wallet.dao;

import se.lexicon.wallet.model.Transaction;

import java.util.List;
import java.util.Optional;

public interface TransactionDao {

    Transaction save(Transaction transaction);

    Optional<Transaction> findById(String id);

    List<Transaction> findByWalletId(Long walletId);
}
