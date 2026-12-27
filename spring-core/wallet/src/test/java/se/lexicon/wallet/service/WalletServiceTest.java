
package se.lexicon.wallet.service;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.wallet.config.JavaAppConfig;
import se.lexicon.wallet.dao.TransactionDao;
import se.lexicon.wallet.model.Transaction;
import se.lexicon.wallet.model.TransactionType;
import se.lexicon.wallet.model.Wallet;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WalletServiceTest {

    private WalletService walletService;
    private AnnotationConfigApplicationContext context;
    private TransactionDao transactionDao;

    @BeforeEach
    void setUp() {
        context = new AnnotationConfigApplicationContext(JavaAppConfig.class);
        walletService = context.getBean(WalletService.class);
        transactionDao = context.getBean(TransactionDao.class);
    }

    @AfterEach
    void tearDown() {
        context.close();
    }

    @Test
    void shouldCreateAndFindWallet() {
        Wallet wallet = new Wallet(1L, "Padma", 100.0);

        walletService.createWallet(wallet);

        assertTrue(walletService.findWallet(1L).isPresent());
    }

    @Test
    void shouldDepositMoneyIntoWallet() {
        Wallet wallet = new Wallet(1L, "Padma", 100.0);
        walletService.createWallet(wallet);

        walletService.deposit(1L, 50.0);

        assertEquals(150.0,
                walletService.findWallet(1L).orElseThrow().getBalance());
    }

    @Test
    void shouldThrowExceptionWhenWalletDoesNotExist() {
        assertThrows(IllegalArgumentException.class,
                () -> walletService.deposit(99L, 50.0));
    }

    @Test
    void shouldRejectWalletWithBalanceBelowMinimum() {
        Wallet wallet = new Wallet(2L, "Alex", 40.0);

        assertThrows(IllegalArgumentException.class,
                () -> walletService.createWallet(wallet));
    }

    @Test
    void shouldAcceptWalletWithMinimumBalance() {
        Wallet wallet = new Wallet(3L, "Alex", 50.0);

        assertDoesNotThrow(() -> walletService.createWallet(wallet));

        assertTrue(walletService.findWallet(3L).isPresent());
    }

    @Test
    void shouldAcceptDepositAtMaximumLimit() {
        Wallet wallet = new Wallet(4L, "Alex", 100.0);
        walletService.createWallet(wallet);

        assertDoesNotThrow(() -> walletService.deposit(4L, 1000.0));

        assertEquals(1100.0,
                walletService.findWallet(4L).orElseThrow().getBalance());
    }

    @Test
    void shouldRejectDepositAboveMaximumLimit() {
        Wallet wallet = new Wallet(5L, "Alex", 100.0);
        walletService.createWallet(wallet);

        assertThrows(IllegalArgumentException.class,
                () -> walletService.deposit(5L, 1000.01));

        assertEquals(100.0,
                walletService.findWallet(5L).orElseThrow().getBalance());
    }

    @Test
    void shouldRecordDepositTransaction() {
        // Arrange: create a wallet
        Wallet wallet = new Wallet(6L, "Alex", 100.0);
        walletService.createWallet(wallet);

        // Act: deposit money
        walletService.deposit(6L, 200.0);

        // Assert: verify transaction history
        List<Transaction> transactions =
                transactionDao.findByWalletId(6L);

        assertEquals(1, transactions.size());

        Transaction transaction = transactions.getFirst();

        assertEquals(6L, transaction.getWalletId());
        assertEquals(TransactionType.DEPOSIT, transaction.getType());
        assertEquals(200.0,
                transaction.getAmount().doubleValue());

        assertNotNull(transaction.getTransactionId());
        assertFalse(transaction.getTransactionId().isBlank());
    }

    @Test
    void shouldWithdrawMoneyFromWallet() {
        // Arrange
        Wallet wallet = new Wallet(7L, "Alex", 500.0);
        walletService.createWallet(wallet);

        // Act
        walletService.withdraw(7L, 150.0);

        // Assert
        Wallet updatedWallet = walletService.findWallet(7L).orElseThrow();

        assertEquals(350.0, updatedWallet.getBalance());

        List<Transaction> transactions =
                transactionDao.findByWalletId(7L);

        assertEquals(1, transactions.size());

        Transaction transaction = transactions.getFirst();

        assertEquals(TransactionType.WITHDRAW, transaction.getType());
        assertEquals(150.0, transaction.getAmount().doubleValue());
        assertNotNull(transaction.getTransactionId());
    }

    @Test
    void shouldRejectWithdrawalAboveAvailableBalance() {
        Wallet wallet = new Wallet(8L, "Alex", 100.0);
        walletService.createWallet(wallet);

        assertThrows(
                IllegalArgumentException.class,
                () -> walletService.withdraw(8L, 150.0)
        );

        assertEquals(
                100.0,
                walletService.findWallet(8L).orElseThrow().getBalance()
        );

        assertTrue(transactionDao.findByWalletId(8L).isEmpty());
    }

    @Test
    void shouldRejectZeroOrNegativeWithdrawal() {
        Wallet wallet = new Wallet(9L, "Alex", 100.0);
        walletService.createWallet(wallet);

        assertThrows(
                IllegalArgumentException.class,
                () -> walletService.withdraw(9L, 0.0)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> walletService.withdraw(9L, -50.0)
        );

        assertEquals(
                100.0,
                walletService.findWallet(9L).orElseThrow().getBalance()
        );

        assertTrue(transactionDao.findByWalletId(9L).isEmpty());
    }
}
