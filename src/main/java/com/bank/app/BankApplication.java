package com.bank.app;

import com.bank.service.BankService;
import com.bank.model.Bank;
import com.bank.model.Transaction;
import com.bank.dao.BankDAO;

import java.util.*;

public class BankApplication {
    private static BankService bankService = new BankService();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankDAO dao = new BankDAO();

        System.out.println("Enter Account Number to continue:");
        long searchAccount;

        while (true) {
            try {
                searchAccount = sc.nextLong();
                sc.nextLine();

                if (searchAccount <= 0) {
                    System.out.println("Account number must be positive. Try again.");
                    continue;
                }

                break;

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid account number.");
                sc.nextLine();
            }
        }
        Bank b = dao.getAccountByNumber(searchAccount);

        if (b == null) {
            System.out.println("Account not found!");
            sc.close();
            return;
        }

        double amount;
        int choice = -1;
        do {
            System.out.println("1. Display complete Details" + "\n2. Deposit Amount" + "\n3. Withdraw Amount"
                    + "\n4. Check Balance" + "\n5. Display Account Summary" + "\n6. Check Minimum Balance"
                    + "\n7. Create New Account" + "\n8. Switch Account\n" + "\n9. Display Transaction History"
                    + "\n0. Exit");
            System.out.print("Enter the choice: ");
            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid numbe. ");
                sc.nextLine();
                continue;
            }
            switch (choice) {
                case 1:
                    b.displayCompleteDetails();

                    break;
                case 2:

                    System.out.println("Enter the deposit amount");

                    try {
                        amount = sc.nextDouble();
                        sc.nextLine();

                        boolean success = bankService.deposit(
                                b.getAccountNumber(), amount);

                        if (success) {
                            b = dao.getAccountByNumber(b.getAccountNumber());

                            System.out.println("Deposit successful!");
                            System.out.println("Updated balance: " + b.getBalance());

                        } else {
                            System.out.println("Deposit failed!");
                        }

                    } catch (InputMismatchException e) {
                        System.out.println("Please enter a valid amount.");
                        sc.nextLine();
                    }

                    break;
                case 3:

                    System.out.print("Enter withdrawal amount: ");

                    try {
                        amount = sc.nextDouble();
                        sc.nextLine();

                        boolean success = bankService.withdraw(
                                b.getAccountNumber(), amount);

                        if (success) {
                            System.out.println("Withdrawal successful!");

                            b = dao.getAccountByNumber(b.getAccountNumber());

                            System.out.println("Updated balance: " + b.getBalance());
                        } else {
                            System.out.println("Withdrawal failed!");
                        }

                    } catch (InputMismatchException e) {
                        System.out.println("Please enter a valid amount.");
                        sc.nextLine();
                    }

                    break;
                case 4:

                    System.out.println("Current Balance: " + b.checkBalance());
                    break;
                case 5:
                    String summary = b.createAccountSummary();
                    System.out.println(summary);
                    break;
                case 6:
                    System.out.println("Enter the minimumBalance");
                    try {
                        double minimumBalance = sc.nextDouble();
                        sc.nextLine();
                        boolean checkMinimumBalance = b.hasMinimumBalance(minimumBalance);
                        if (checkMinimumBalance) {
                            System.out.println("Mininum balance is maintained.");
                        } else {
                            System.out.println("Minimum balance is not maintained.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("please enter a valid number.");
                        sc.nextLine();
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid minimum balance: " + e.getMessage());
                    }
                    break;
                case 7: {
                    System.out.println("Enter the BankName:");

                    String newBankName = sc.nextLine();

                    System.out.println("Enter the UserId:");

                    int newUserId;

                    while (true) {
                        try {
                            newUserId = sc.nextInt();
                            sc.nextLine();

                            if (newUserId <= 0) {
                                System.out.println("User ID must be positive. Try again.");
                                continue;
                            }

                            break;

                        } catch (InputMismatchException e) {
                            System.out.println("Please enter a valid User ID.");
                            sc.nextLine();
                        }
                    }

                    System.out.println("Enter the UserName:");
                    String newUserName = sc.nextLine();

                    long newAccountNumber = 0;
                    boolean exists;

                    do {
                        exists = false;

                        System.out.println("Enter Account Number:");

                        try {
                            newAccountNumber = sc.nextLong();
                            sc.nextLine();

                        } catch (InputMismatchException e) {
                            System.out.println("Please enter a valid account number.");
                            sc.nextLine();
                            exists = true;
                            continue;
                        }

                        if (newAccountNumber <= 0) {
                            exists = true;
                            System.out.println("Account number must be positive.");
                            continue;
                        }

                        Bank existingAccount = dao.getAccountByNumber(newAccountNumber);

                        if (existingAccount != null) {
                            exists = true;
                            System.out.println("Account already exists! Enter another account number.");
                        }

                    } while (exists);

                    System.out.println("Enter Account Type:");
                    String newAccountType = sc.nextLine();

                    double newBalance;

                    while (true) {
                        try {
                            System.out.println("Enter Opening Balance:");

                            newBalance = sc.nextDouble();
                            sc.nextLine();

                            if (!Double.isFinite(newBalance) || newBalance < 0) {
                                System.out.println("Invalid balance! Enter a finite, non-negative amount.");
                                continue;
                            }

                            break;

                        } catch (InputMismatchException e) {
                            System.out.println("Please enter a valid balance.");
                            sc.nextLine();
                        }
                    }
                    try {
                        Bank newAccount = new Bank(
                                newBankName,
                                newUserId,
                                newUserName,
                                newAccountNumber,
                                newAccountType,
                                newBalance);

                        boolean created = dao.createAccount(newAccount);

                        if (created) {
                            System.out.println("Account created successfully in MySQL!");
                        } else {
                            System.out.println("Account creation failed!");
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println("Account creation failed: " + e.getMessage());
                    }
                    break;
                }

                case 8: {
                    System.out.println("Enter Account Number to switch:");

                    long switchAccountNumber;

                    while (true) {
                        try {
                            switchAccountNumber = sc.nextLong();
                            sc.nextLine();

                            if (switchAccountNumber <= 0) {
                                System.out.println("Account number must be positive. Try again.");
                                continue;
                            }

                            break;

                        } catch (InputMismatchException e) {
                            System.out.println("Please enter a valid account number.");
                            sc.nextLine();
                        }
                    }

                    Bank switchedAccount = dao.getAccountByNumber(switchAccountNumber);

                    if (switchedAccount != null) {
                        b = switchedAccount;
                        System.out.println("Account switched successfully!");
                    } else {
                        System.out.println("Account not found!");
                    }

                    break;
                }

                case 9:
                    List<Transaction> transactions = dao.getTransactionHistory(b.getAccountNumber());

                    if (transactions.isEmpty()) {
                        System.out.println("No transactions found.");
                    } else {
                        System.out.println("----- Transaction History -----");

                        for (Transaction transaction : transactions) {
                            System.out.println("Type: " +
                                    transaction.getTransactionType());

                            System.out.println("Amount: " +
                                    transaction.getAmount());

                            System.out.println("Date: " +
                                    transaction.getDateTime());

                            System.out.println("----------------------------");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Thanks for using our application");
                    break;
                default:
                    System.out.println("Invalid- choice Enter again: ");

            }
        } while (choice != 0);

        sc.close();

    }
}
