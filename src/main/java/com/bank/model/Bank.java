package com.bank.model;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;

public class Bank {
    private String bankName;
    private int userId;
    private String userName;
    private long accountNumber;
    private String accountType;
    private double balance;
    private ArrayList<Transaction> transactions = new ArrayList<>();

    public Bank(String bankName, int userId, String userName, long accountNumber, String accountType,
            double balance) {

        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException(
                    "Invalid balance");
        }
        if (bankName == null || bankName.isBlank()) {
            throw new IllegalArgumentException("Invalid bank name");
        }

        if (accountNumber <= 0) {
            throw new IllegalArgumentException(
                    "Invalid account number");
        }
        if (userName == null || userName.isBlank()) {
            throw new IllegalArgumentException("Invalid username");
        }
        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }
        if (accountType == null || accountType.isBlank()) {
            throw new IllegalArgumentException("Invalid account type");
        }

        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;

    }
    // Getters

    public String getBankName() {
        return bankName;
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Setters

    public void setBankName(String bankName) {
        if (bankName == null || bankName.isBlank()) {
            throw new IllegalArgumentException("Invalid BankName");
        }
        this.bankName = bankName;
    }

    public void setUserName(String userName) {
        if (userName == null || userName.isBlank()) {
            throw new IllegalArgumentException("Invalid username");
        }
        this.userName = userName;
    }

    public void setAccountType(String accountType) {
        if (accountType == null || accountType.isBlank()) {
            throw new IllegalArgumentException("Invalid AccountType");
        }

        this.accountType = accountType;
    }

    public void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
    }

    public void displayUserDetails() {
        System.out.println("User Id: " + userId);
        System.out.println("user Name: " + userName);
    }

    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Current Balance: " + balance);

    }

   public  String createAccountSummary() {
        String summary = "Bank Name: " + bankName + "\n User Name: " + userName + "\n Account Number: " + accountNumber
                + "\n Account Type: " + accountType + "\n Balance: " + balance;
        return summary;
    }

   public  boolean hasMinimumBalance(double minimumBalance) {
        if (!Double.isFinite(minimumBalance) || minimumBalance < 0) {
            throw new IllegalArgumentException("Invalid minimum balance");
        }
        return balance >= minimumBalance;
    }

    public boolean deposit(double amount) {

        if (amount > 0 && Double.isFinite(amount)) {
            balance += amount;
            transactions.add(new Transaction("DEPOSIT", amount));
            return true;

        }

        return false;
    }

   public boolean withdraw(double amount) {

        if (amount > 0 && Double.isFinite(amount) && amount <= balance) {
            balance -= amount;
            transactions.add(new Transaction("WITHDRAWAL", amount));
            return true;
        }

        return false;
    }

   public  double checkBalance() {
        return balance;
    }

    public void displayCompleteDetails() {
        displayBankDetails();
        displayUserDetails();
        displayAccountDetails();
    }

    public boolean matchesAccountNumber(long searchAccountNumber) {
        return this.accountNumber == searchAccountNumber;
    }

   public void displayTransactionHistory() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        System.out.println("Transaction History:");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a");
        for (Transaction transaction : transactions) {
            System.out.println("Type: " + transaction.getTransactionType());
            System.out.println("Amount: " + transaction.getAmount());
            System.out.println("Date & Time: " + transaction.getDateTime().format(formatter));
            System.out.println("----------------------------");
        }
    }

}