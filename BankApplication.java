import java.util.*;

public class BankApplication {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of accounts to create:");

        int numberofAccounts;
        while (true) {
            try {
                numberofAccounts = sc.nextInt();
                sc.nextLine();
                if (numberofAccounts <= 0) {
                    System.out.println("Number of accounts must be positive.");
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid integer");
                sc.nextLine();
            }
        }
        ArrayList<Bank> bankAccounts = new ArrayList<>();
        for (int i = 0; i < numberofAccounts; i++) {

            System.out.println("Enter the BankName:");
            String bankName = sc.nextLine();

            System.out.println("Enter the UserId:");
            int userId;
            while (true) {
                try {
                    userId = sc.nextInt();
                    sc.nextLine();
                    if (userId <= 0) {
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
            String userName = sc.nextLine();

            long accountNumber = 0;
            boolean exists;

            do {
                exists = false;

                System.out.println("Enter the account number:");
                try {
                    accountNumber = sc.nextLong();
                    sc.nextLine();
                } catch (InputMismatchException e) {
                    System.out.println("Please enter a valid account number.");
                    sc.nextLine();
                    exists = true;
                    continue;
                }
                if (accountNumber <= 0) {
                    exists = true;
                    System.out.println("Account number must be positive.");
                    continue;
                }

                for (int j = 0; j < i; j++) {

                    if (bankAccounts.get(j).matchesAccountNumber(accountNumber)) {
                        exists = true;
                        System.out.println("Account already exists! Enter another account number.");
                        break;
                    }

                }

            } while (exists);

            System.out.println("Enter the account type:");
            String accountType = sc.nextLine();

            double balance;

            while (true) {
                try {
                    System.out.println("Enter the Opening Balance:");

                    balance = sc.nextDouble();
                    sc.nextLine();

                    if (!Double.isFinite(balance) || balance < 0) {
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
                        bankName, userId, userName,
                        accountNumber, accountType, balance);

                bankAccounts.add(newAccount);
            } catch (IllegalArgumentException e) {
                System.out.println("Account creation failed: " + e.getMessage());
                i--;
            }

        }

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
        Bank b=null;
        for (int i = 0; i < bankAccounts.size(); i++) {

            if (bankAccounts.get(i).matchesAccountNumber(searchAccount)) {
                b = bankAccounts.get(i);
                break;
            }
        }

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
                        double depamount = sc.nextDouble();
                        sc.nextLine();
                        boolean check = b.deposit(depamount);
                        if (check) {
                            System.out.println("Deposit successfull" + "\nThe updated amount: " + b.checkBalance());
                        } else {
                            System.out.println("deposit faild");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter a valid amount.");
                        sc.nextLine();
                    }

                    break;
                case 3:
                    System.out.println("Enter the withdrawl amount: ");
                    try {
                        amount = sc.nextDouble();
                        sc.nextLine();
                        boolean withdrawamount = b.withdraw(amount);

                        if (withdrawamount) {
                            System.out.println("Withdraw successfull" + "The Remaining Balance: " + b.checkBalance());
                        } else {
                            System.out.println("withdraw faid");
                        }

                    } catch (InputMismatchException e) {
                        System.out.println("please enter a valid amount");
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

                        for (Bank account : bankAccounts) {
                            if (account.matchesAccountNumber(newAccountNumber)) {
                                exists = true;
                                System.out.println("Account already exists! Enter another account number.");
                                break;
                            }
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

                        bankAccounts.add(newAccount);

                        System.out.println("Account created successfully!");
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

    boolean found = false;

    for (Bank account : bankAccounts) {
        if (account.matchesAccountNumber(switchAccountNumber)) {
            b = account;
            found = true;
            System.out.println("Account switched successfully!");
            break;
        }
    }

    if (!found) {
        System.out.println("Account not found!");
    }

    break;
}

                case 9:

                    b.displayTransactionHistory();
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
