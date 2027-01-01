package com.futminna.sen200.lab2;

import java.util.List;

public class BankDemo {
    public static void main(String[] args) {
        List<BankAccount> accounts = List.of(
                new SavingsAccount("SA001", "Amina Bello", 5000),
                new CurrentAccount("CA001", "Chidi Okafor", 5000, 3000));

        for (BankAccount account : accounts) {
            System.out.println(account.getClass().getSimpleName() + " - " + account.getAccountName());
            try {
                account.withdraw(4500); // same call, different behaviour
                System.out.printf("  Withdrawal successful. Balance: NGN %.2f%n", account.getBalance());
            } catch (IllegalStateException e) {
                System.out.println("  Withdrawal refused: " + e.getMessage());
            }
        }
    }
}
