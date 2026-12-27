package se.lexicon.wallet.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WalletTest {

    @Test
    void shouldIncreaseBalanceForValidDeposit() {
        Wallet wallet = new Wallet(1L, "Padma", 100.0);

        wallet.deposit(50.0);

        assertEquals(150.0, wallet.getBalance());
    }

    @Test
    void shouldDecreaseBalanceForValidWithdrawal() {
        Wallet wallet = new Wallet(1L, "Padma", 100.0);

        wallet.withdraw(40.0);

        assertEquals(60.0, wallet.getBalance());
    }

    @Test
    void shouldRejectInvalidDepositAmountsAndPreserveBalance() {
        double[] invalidAmounts = {
                0.0,
                -50.0,
                Double.NaN,
                Double.POSITIVE_INFINITY,
                Double.NEGATIVE_INFINITY
        };

        for (double amount : invalidAmounts) {
            Wallet wallet = new Wallet(1L, "Padma", 100.0);

            assertThrows(
                    IllegalArgumentException.class,
                    () -> wallet.deposit(amount)
            );
            assertEquals(100.0, wallet.getBalance());
        }
    }

    @Test
    void shouldRejectInvalidWithdrawalAmountsAndPreserveBalance() {
        double[] invalidAmounts = {
                0.0,
                -50.0,
                Double.NaN,
                Double.POSITIVE_INFINITY,
                Double.NEGATIVE_INFINITY
        };

        for (double amount : invalidAmounts) {
            Wallet wallet = new Wallet(1L, "Padma", 100.0);

            assertThrows(
                    IllegalArgumentException.class,
                    () -> wallet.withdraw(amount)
            );
            assertEquals(100.0, wallet.getBalance());
        }
    }
}
