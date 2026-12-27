
package se.lexicon.wallet.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    @Test
    void shouldCreateTransactionWithValidValues() {
        Transaction transaction = new Transaction(
                1L,
                TransactionType.DEPOSIT,
                new BigDecimal("100.00")
        );

        assertEquals(1L, transaction.getWalletId());
        assertEquals(TransactionType.DEPOSIT, transaction.getType());
        assertEquals(new BigDecimal("100.00"), transaction.getAmount());
        assertNotNull(transaction.getDateTime());
        assertNull(transaction.getTransactionId());
    }


    @Test
    void shouldRejectNullWalletId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Transaction(
                        null,
                        TransactionType.DEPOSIT,
                        new BigDecimal("100.00")
                )
        );
    }

    @Test
    void shouldRejectNonPositiveWalletId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Transaction(
                        0L,
                        TransactionType.DEPOSIT,
                        new BigDecimal("100.00")
                )
        );
    }

    @Test
    void shouldRejectNullTransactionType() {
        assertThrows(NullPointerException.class, () ->
                new Transaction(
                        1L,
                        null,
                        new BigDecimal("100.00")
                )
        );
    }

    @Test
    void shouldRejectZeroOrNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () ->
                new Transaction(
                        1L,
                        TransactionType.DEPOSIT,
                        BigDecimal.ZERO
                )
        );

        assertThrows(IllegalArgumentException.class, () ->
                new Transaction(
                        1L,
                        TransactionType.DEPOSIT,
                        new BigDecimal("-10.00")
                )
        );
    }


    @Test
    void shouldAssignTransactionId() {
        Transaction transaction = new Transaction(
                1L,
                TransactionType.DEPOSIT,
                new BigDecimal("100.00")
        );

        transaction.setTransactionId("transaction-123");

        assertEquals("transaction-123", transaction.getTransactionId());
    }

    @Test
    void shouldRejectEmptyTransactionId() {
        Transaction transaction = new Transaction(
                1L,
                TransactionType.DEPOSIT,
                new BigDecimal("100.00")
        );

        assertThrows(IllegalArgumentException.class, () ->
                transaction.setTransactionId(" ")
        );
    }

    @Test
    void shouldRejectChangingTransactionId() {
        Transaction transaction = new Transaction(
                1L,
                TransactionType.DEPOSIT,
                new BigDecimal("100.00")
        );

        transaction.setTransactionId("transaction-123");

        assertThrows(IllegalStateException.class, () ->
                transaction.setTransactionId("transaction-456")
        );
    }

    @Test
    void shouldRejectNullAmount() {
        assertThrows(NullPointerException.class, () ->
                new Transaction(
                        1L,
                        TransactionType.DEPOSIT,
                        null
                )
        );
    }

}
