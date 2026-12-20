package se.lexicon.wallet.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.lexicon.wallet.dao.WalletDaoImpl;
import se.lexicon.wallet.model.Wallet;

import static org.junit.jupiter.api.Assertions.*;

class WalletServiceTest {

    private WalletService walletService;

    @BeforeEach
    void setUp() {
        walletService = new WalletServiceImpl(new WalletDaoImpl());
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
}