package com.futminna.sen200.lab2;

public class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 1000.00;

    public SavingsAccount(String number, String name, double balance) {
        super(number, name, balance);
        if (balance < MINIMUM_BALANCE)
            throw new IllegalArgumentException("Savings needs at least NGN 1,000.00");
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal must be positive");
        if (getBalance() - amount < MINIMUM_BALANCE)
            throw new IllegalStateException("Minimum balance of NGN 1,000.00 must remain");
        debit(amount);
    }
}
