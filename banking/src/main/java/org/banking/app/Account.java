package org.banking.app;

import java.util.ArrayList;
import java.util.List;

public class Account implements AccountService {

    private final List<Transaction> transactions = new ArrayList<>();
    private int balance = 0;

    @Override
    public void deposit(int amount, String date) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (date == null || date.trim().isEmpty()) throw new IllegalArgumentException("Invalid date");

        balance += amount;
        transactions.add(new Transaction(date, amount, balance));
    }

    @Override
    public void withdraw(int amount, String date) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (date == null || date.trim().isEmpty()) throw new IllegalArgumentException("Invalid date");
        if (amount > balance) throw new IllegalArgumentException("Insufficient balance");

        balance -= amount;
        transactions.add(new Transaction(date, -amount, balance));
    }

    @Override
    public void printStatement() {
        System.out.println("DATE | AMOUNT | BALANCE");
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            System.out.println(t.getDate() + " | " + t.getAmount() + " | " + t.getBalance());
        }
    }
}
