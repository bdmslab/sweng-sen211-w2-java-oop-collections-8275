package com.futminna.sen200.lab2;

public class CurrentAccount extends BankAccount {
    private final double overdraftLimit;

    public CurrentAccount(String number, String name, double balance, double overdraftLimit) {
        super(number, name, balance);
        if (overdraftLimit < 0)
            throw new IllegalArgumentException("Overdraft limit cannot be negative");
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal must be positive");
        if (getBalance() - amount < -overdraftLimit)
            throw new IllegalStateException("Overdraft limit exceeded");
        debit(amount);
    }
}
