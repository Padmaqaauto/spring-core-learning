
package se.lexicon.wallet.service;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.wallet.config.JavaAppConfig;
import se.lexicon.wallet.model.Wallet;

import static org.junit.jupiter.api.Assertions.*;

class WalletServiceTest {

    private WalletService walletService;
    private AnnotationConfigApplicationContext context;

    @BeforeEach
    void setUp() {
        context = new AnnotationConfigApplicationContext(JavaAppConfig.class);
        walletService = context.getBean(WalletService.class);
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
}
