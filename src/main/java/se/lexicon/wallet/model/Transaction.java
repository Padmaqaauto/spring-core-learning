package se.lexicon.wallet.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Transaction {

    private String transactionId;
    private final Long walletId;
    private final TransactionType type;
    private final BigDecimal amount;
    private final LocalDateTime dateTime;

    public Transaction(Long walletId, TransactionType transactionType, BigDecimal amount) {
        if (walletId == null) {
            throw new IllegalArgumentException("Wallet ID cannot be null.");
        }

        if (walletId <= 0) {
            throw new IllegalArgumentException("Wallet ID must be positive.");
        }

        this.type = Objects.requireNonNull(
                transactionType,
                "Transaction type cannot be null."
        );
        this.amount = Objects.requireNonNull(amount, "Amount cannot be null.");

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive.");
        }

        this.walletId = walletId;
        this.dateTime = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public TransactionType getType() {
        return type;
    }

    public Long getWalletId() {
        return walletId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setTransactionId(String transactionId) {
        if (transactionId == null || transactionId.isBlank()) {
            throw new IllegalArgumentException("Transaction ID cannot be empty.");
        }

        if (this.transactionId != null) {
            throw new IllegalStateException("Transaction ID has already been assigned.");
        }

        this.transactionId = transactionId;
    }

    @Override
    public String toString() {
        return "[" + dateTime + "] TransactionID: " + transactionId
                + ", WalletID: " + walletId
                + ", " + type + ": SEK " + amount;
    }
}
