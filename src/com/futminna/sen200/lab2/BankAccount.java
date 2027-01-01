package com.futminna.sen200.lab2;

public abstract class BankAccount {
    private final String accountNumber;
    private final String accountName;
    private double balance;

    protected BankAccount(String accountNumber, String accountName, double balance) {
        if (accountNumber == null || accountNumber.isBlank())
            throw new IllegalArgumentException("Account number is required");
        if (accountName == null || accountName.isBlank())
            throw new IllegalArgumentException("Account name is required");
        if (balance < 0)
            throw new IllegalArgumentException("Opening balance cannot be negative");
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive");
        balance += amount;
    }

    public double getBalance() { return balance; }
    public String getAccountNumber() { return accountNumber; }
    public String getAccountName() { return accountName; }

    // Subclasses call this only after checking their own withdrawal rules
    protected void debit(double amount) { balance -= amount; }

    public abstract void withdraw(double amount);
}
