package com.bank.service;

import com.bank.dao.BankDAO;
import com.bank.model.Bank;

public class BankService {

    private BankDAO bankDAO = new BankDAO();

    public boolean withdraw(long accountNumber, double amount) {

        // 1. Validate withdrawal amount
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }

        // 2. Check whether account exists
        Bank bank = bankDAO.getAccountByNumber(accountNumber);

        if (bank == null) {
            System.out.println("Account not found.");
            return false;
        }

        // 3. Check sufficient balance
        if (bank.getBalance() < amount) {
            System.out.println("Insufficient balance.");
            return false;
        }

        // 4. Perform database withdrawal
        return bankDAO.withdraw(accountNumber, amount);
    }

    public boolean deposit(long accountNumber, double amount) {

    // 1. Validate deposit amount
    if (!Double.isFinite(amount) || amount <= 0) {
        System.out.println("Invalid deposit amount.");
        return false;
    }

    // 2. Check whether account exists
    Bank bank = bankDAO.getAccountByNumber(accountNumber);

    if (bank == null) {
        System.out.println("Account not found.");
        return false;
    }

    // 3. Perform database deposit
    return bankDAO.deposit(accountNumber, amount);
}
}