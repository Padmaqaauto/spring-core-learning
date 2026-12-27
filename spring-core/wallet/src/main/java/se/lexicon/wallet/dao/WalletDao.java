package se.lexicon.wallet.dao;

import se.lexicon.wallet.model.Wallet;

import java.util.Optional;

public interface WalletDao {

    void save(Wallet wallet);

    Optional<Wallet> findById(Long id);
}
