package se.lexicon.wallet.dao.impl;

import org.springframework.stereotype.Repository;
import se.lexicon.wallet.dao.TransactionDao;
import se.lexicon.wallet.model.Transaction;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class TransactionDaoImpl implements TransactionDao {

    private final Map<String, Transaction> transactions = new HashMap<>();

    @Override
    public Transaction save(Transaction transaction) {

        if(transaction == null) {
            throw new IllegalArgumentException(
                    "Transaction cannot be null."
            );
        }

        transaction.setTransactionId(UUID.randomUUID().toString());
        transactions.put(transaction.getTransactionId(), transaction);
        return transaction;
    }

    @Override
    public Optional<Transaction> findById(String id){
        return Optional.ofNullable(transactions.get(id));
    }

    @Override
    public List<Transaction> findByWalletId(Long walletId) {
        if (walletId == null) {
            throw new IllegalArgumentException("Wallet ID cannot be null.");
        }
        return transactions.values()
                .stream()
                .filter(transaction ->
                        transaction.getWalletId().equals(walletId))
                .toList();
    }


}
