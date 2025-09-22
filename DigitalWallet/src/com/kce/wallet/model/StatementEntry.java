package com.kce.wallet.model;

import java.time.LocalDateTime;

public class StatementEntry {
    private String transactionId;
    private String type;
    private double amount;
    private double balanceAfter;
    private LocalDateTime timestamp;

    public StatementEntry(String transactionId, String type, double amount, double balanceAfter) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now();
    }
    public String toString() {
        return timestamp + " | " + type + " | Amount: " + amount + " | Balance: " + balanceAfter;
    }
}
