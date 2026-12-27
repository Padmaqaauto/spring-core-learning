package se.lexicon.wallet.service;

import org.springframework.stereotype.Service;
import se.lexicon.wallet.config.WalletLimitConfig;
import se.lexicon.wallet.dao.TransactionDao;
import se.lexicon.wallet.dao.WalletDao;
import se.lexicon.wallet.model.Transaction;
import se.lexicon.wallet.model.TransactionType;
import se.lexicon.wallet.model.Wallet;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class WalletServiceImpl implements WalletService{

    private final WalletDao walletDao;
    private final WalletLimitConfig walletLimitConfig;
    private final TransactionDao transactionDao;

    public WalletServiceImpl(
            WalletDao walletDao,
            WalletLimitConfig walletLimitConfig,
            TransactionDao transactionDao
    ) {
        this.walletDao = walletDao;
        this.walletLimitConfig = walletLimitConfig;
        this.transactionDao = transactionDao;
    }

    @Override
    public void createWallet(Wallet wallet) {

        if(java.math.BigDecimal.valueOf(wallet.getBalance())
                .compareTo(walletLimitConfig.getMinimumBalance()) < 0) {
            throw new IllegalArgumentException(
                    "Initial balance must be at least "
                    + walletLimitConfig.getMinimumBalance()
            );
        }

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

        if(java.math.BigDecimal.valueOf(amount)
                .compareTo(walletLimitConfig.getMaximumDeposit()) > 0) {

            throw new IllegalArgumentException(
                    "Deposit cannot exceed "
                    + walletLimitConfig.getMaximumDeposit()
            );
        }

        wallet.deposit(amount);
        walletDao.save(wallet);

        Transaction transaction = new Transaction(
                id,
                TransactionType.DEPOSIT,
                BigDecimal.valueOf(amount)
        );

        transactionDao.save(transaction);
    }

    @Override
    public void withdraw(Long id, double amount) {

        Wallet wallet = walletDao.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Wallet not found: " + id));

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be greater than zero."
            );
        }

        wallet.withdraw(amount);
        walletDao.save(wallet);

        Transaction transaction = new Transaction(
                id,
                TransactionType.WITHDRAW,
                BigDecimal.valueOf(amount)
        );

        transactionDao.save(transaction);
    }
}
