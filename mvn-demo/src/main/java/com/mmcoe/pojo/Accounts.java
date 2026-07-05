package com.mmcoe.pojo;

public class Accounts {
    private double balance;
    
    public Accounts(double balance) {
        this.balance = balance;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public double deposit(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Invalid deposit amount entered");
        }
        balance += amount;
        return balance;
    }
    
    public double withdraw(double amount) throws BalanceException {
        if (amount < 0) {
            throw new IllegalArgumentException("Invalid withdraw amount entered");
        }
        if (balance < amount) {
            throw new BalanceException("Insufficient balance. Tried to withdraw: " + amount);
        }
        balance -= amount;
        return balance;
    }
}
