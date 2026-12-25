package se.lexicon.wallet.model;

public class Wallet {
    private Long id;
    private String owner;
    private double balance;

    public Wallet(Long id, String owner, double balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be a finite positive number."
            );
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be a finite positive number."
            );
        }

        if (amount > balance) {
            throw new IllegalArgumentException(
                    "Insufficient wallet balance."
            );
        }

        balance -= amount;
    }
}