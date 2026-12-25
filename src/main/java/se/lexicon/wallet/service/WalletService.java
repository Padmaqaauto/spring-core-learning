package se.lexicon.wallet.service;

import se.lexicon.wallet.model.Wallet;

import java.util.Optional;

public interface WalletService {

    void createWallet(Wallet wallet);

    Optional<Wallet> findWallet(Long id);

    void deposit(Long id, double amount);

    void withdraw(Long id, double amount);
}
