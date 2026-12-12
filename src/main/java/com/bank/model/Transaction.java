package com.bank.model;
import java.time.LocalDateTime;

public class Transaction {

    private String transactionType;
    private double amount;
    private LocalDateTime dateTime;

    // Constructor 1: For new transactions
    public Transaction(String transactionType, double amount) {
        this(transactionType, amount, LocalDateTime.now());
    }

    // Constructor 2: For transactions retrieved from MySQL
    public Transaction(String transactionType, double amount,
                LocalDateTime dateTime) {

        this.transactionType = transactionType;
        this.amount = amount;
        this.dateTime = dateTime;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }
}
