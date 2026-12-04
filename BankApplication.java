import java.util.*;

public class BankApplication {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of accounts to create:");

        int numberofAccounts = sc.nextInt();
        sc.nextLine();
        if (numberofAccounts <= 0) {
            System.out.println("Number of accounts must be positive.");
            sc.close();
            return;
        }

        ArrayList<Bank> bankAccounts = new ArrayList<>();
        for (int i = 0; i < numberofAccounts; i++) {

            System.out.println("Enter the BankName:");
            String bankName = sc.nextLine();

            System.out.println("Enter the UserId:");
            int userId = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter the UserName:");
            String userName = sc.nextLine();

            long accountNumber;
            boolean exists;

            do {
                exists = false;

                System.out.println("Enter the account number:");
                accountNumber = sc.nextLong();
                sc.nextLine();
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

            do {
                System.out.println("Enter the Opening Balance:");
                balance = sc.nextDouble();
                sc.nextLine();

                if (!Double.isFinite(balance) || balance < 0) {
                    System.out.println("Invalid balance! Enter again.");
                }

            } while (!Double.isFinite(balance) || balance < 0);

            bankAccounts.add(new Bank(
                    bankName, userId, userName,
                    accountNumber, accountType, balance));
        }

        System.out.println("Enter Account Number to continue:");
        long searchAccount = sc.nextLong();
        sc.nextLine();
        Bank b = null;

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
        int choice;
        do {
            System.out.println("1. Display complete Details" + "\n2. Deposit Amount" + "\n3. Withdraw Amount"
                    + "\n4. Check Balance" + "\n5. Display Account Summary" + "\n6. Check Minimum Balance"
                    + "\n7. Create New Account" + "\n8. Switch Account\n" + "\n9. Display Transaction History"
                    + "\n0. Exit");
            System.out.print("Enter the choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    b.displayCompleteDetails();

                    break;
                case 2:
                    System.out.println("Enter the deposit amount");
                    double depamount = sc.nextDouble();
                    boolean check = b.deposit(depamount);
                    if (check) {
                        System.out.println("Deposit successfull" + "\nThe updated amount: " + b.checkBalance());
                    } else {
                        System.out.println("deposit faild");
                    }

                    break;
                case 3:
                    System.out.println("Enter the withdrawl amount: ");
                    amount = sc.nextDouble();
                    boolean withdrawamount = b.withdraw(amount);

                    if (withdrawamount) {
                        System.out.println("Withdraw successfull" + "The Remaining Balance: " + b.checkBalance());
                    } else {
                        System.out.println("withdraw faid");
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
                    double minimumBalance = sc.nextDouble();
                    boolean checkMinimumBalance = b.hasMinimumBalance(minimumBalance);
                    if (checkMinimumBalance) {
                        System.out.println("Mininum balance is maintained.");
                    } else {
                        System.out.println("Minimum balance is not maintained.");
                    }
                    break;
                case 7: {
                    System.out.println("Enter the BankName:");

                    String newBankName = sc.nextLine();

                    System.out.println("Enter the UserId:");
                    int newUserId = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter the UserName:");
                    String newUserName = sc.nextLine();

                    long newAccountNumber;
                    boolean exists;

                    do {
                        exists = false;

                        System.out.println("Enter Account Number:");
                        newAccountNumber = sc.nextLong();

                        if (newAccountNumber <= 0) {
                            exists = true;
                            System.out.println("Account number must be positive.");
                            continue;
                        }

                        for (Bank account : bankAccounts) {
                            if (account.matchesAccountNumber(newAccountNumber)) {
                                exists = true;
                                System.out.println("Account already exists!");
                                break;
                            }
                        }

                    } while (exists);

                    sc.nextLine();

                    System.out.println("Enter Account Type:");
                    String newAccountType = sc.nextLine();

                    double newBalance;

                    do {
                        System.out.println("Enter Opening Balance:");
                        newBalance = sc.nextDouble();

                        if (!Double.isFinite(newBalance) || newBalance < 0) {
                            System.out.println("Invalid balance! Enter again.");
                        }

                    } while (!Double.isFinite(newBalance) || newBalance < 0);

                    Bank newAccount = new Bank(
                            newBankName,
                            newUserId,
                            newUserName,
                            newAccountNumber,
                            newAccountType,
                            newBalance);

                    bankAccounts.add(newAccount);

                    System.out.println("Account created successfully!");

                    break;
                }
                case 8: {
                    System.out.println("Enter the account number:");
                    long switchAccountNumber = sc.nextLong();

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
