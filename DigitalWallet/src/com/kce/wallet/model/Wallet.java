package com.kce.wallet.model;

public class Wallet {
    private String walletId;
    private User user;
    private double balance;

    public Wallet(String walletId, User user) {
        this.walletId = walletId;
        this.user = user;
        this.balance = 0.0;
    }

    public String getWalletId() {
        return walletId;
    }

    public User getUser() {
        return user;
    }

    public double getBalance() {
        return balance;
    }

    public void credit(double amount) {
        balance += amount;
    }

    public void debit(double amount) {
        balance -= amount;
    }
}
