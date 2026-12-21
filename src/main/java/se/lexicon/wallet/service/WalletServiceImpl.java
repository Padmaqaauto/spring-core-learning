package se.lexicon.wallet.service;

import org.springframework.stereotype.Service;
import se.lexicon.wallet.dao.WalletDao;
import se.lexicon.wallet.model.Wallet;

import java.util.Optional;

@Service
public class WalletServiceImpl implements WalletService{

    private final WalletDao walletDao;

    public WalletServiceImpl(WalletDao walletDao) {
        this.walletDao = walletDao;
    }

    @Override
    public void createWallet(Wallet wallet) {
        walletDao.save(wallet);
    }

    @Override
    public Optional<Wallet> findWallet(Long id) {
        return walletDao.findById(id);
    }

    @Override
    public void deposit(Long id, double amount) {
        Wallet wallet = walletDao.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Wallet not found: " + id));

        wallet.deposit(amount);
        walletDao.save(wallet);
    }
}
