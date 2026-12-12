package com.bank.dao;
import com.bank.model.Bank;
import com.bank.model.Transaction;
import com.bank.config.DBConnection;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class BankDAO {

    public boolean createAccount(Bank bank) {

        String sql = """
                INSERT INTO accounts
                (account_number, bank_name, user_id,
                 user_name, account_type, balance)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, bank.getAccountNumber());
            ps.setString(2, bank.getBankName());
            ps.setInt(3, bank.getUserId());
            ps.setString(4, bank.getUserName());
            ps.setString(5, bank.getAccountType());

            ps.setBigDecimal(6,
                    BigDecimal.valueOf(bank.getBalance()));

            int rowsInserted = ps.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {
            System.out.println("Account creation failed: " + e.getMessage());
            return false;
        }
    }

    public Bank getAccountByNumber(long accountNumber) {

        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, accountNumber);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Bank(
                            rs.getString("bank_name"),
                            rs.getInt("user_id"),
                            rs.getString("user_name"),
                            rs.getLong("account_number"),
                            rs.getString("account_type"),
                            rs.getBigDecimal("balance").doubleValue());
                }
            }

        } catch (SQLException e) {
            System.out.println("Account retrieval failed: " + e.getMessage());
        }

        return null;
    }

public List<Bank> getAllAccounts() {

    List<Bank> accounts = new ArrayList<>();

    String sql = "SELECT * FROM accounts";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Bank bank = new Bank(
                rs.getString("bank_name"),
                rs.getInt("user_id"),
                rs.getString("user_name"),
                rs.getLong("account_number"),
                rs.getString("account_type"),
                rs.getBigDecimal("balance").doubleValue()
            );

            accounts.add(bank);
        }

    } catch (SQLException e) {
        System.out.println("Unable to retrieve accounts: " + e.getMessage());
    }

    return accounts;
}

public boolean deposit(long accountNumber, double amount) {

    if (!Double.isFinite(amount) || amount <= 0) {
        System.out.println("Invalid deposit amount.");
        return false;
    }

    String updateSql =
        "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

    String transactionSql =
        "INSERT INTO account_transactions " +
        "(account_number, transaction_type, amount) VALUES (?, ?, ?)";

    try (Connection con = DBConnection.getConnection()) {

        con.setAutoCommit(false);

        try (PreparedStatement updatePs = con.prepareStatement(updateSql);
             PreparedStatement transactionPs = con.prepareStatement(transactionSql)) {

            updatePs.setBigDecimal(1, BigDecimal.valueOf(amount));
            updatePs.setLong(2, accountNumber);

            int rowsUpdated = updatePs.executeUpdate();

            if (rowsUpdated == 0) {
                con.rollback();
                return false;
            }

            transactionPs.setLong(1, accountNumber);
            transactionPs.setString(2, "DEPOSIT");
            transactionPs.setBigDecimal(3, BigDecimal.valueOf(amount));

            transactionPs.executeUpdate();

            con.commit();
            return true;

        } catch (SQLException e) {
            con.rollback();
            throw e;
        }

    } catch (SQLException e) {
        System.out.println("Deposit failed: " + e.getMessage());
        return false;
    }
}

public boolean withdraw(long accountNumber, double amount) {

    if (!Double.isFinite(amount) || amount <= 0) {
        System.out.println("Invalid withdrawal amount.");
        return false;
    }

    String updateSql =
        "UPDATE accounts SET balance = balance - ? " +
        "WHERE account_number = ? AND balance >= ?";

    String transactionSql =
        "INSERT INTO account_transactions " +
        "(account_number, transaction_type, amount) VALUES (?, ?, ?)";

    try (Connection con = DBConnection.getConnection()) {

        con.setAutoCommit(false);

        try (PreparedStatement updatePs = con.prepareStatement(updateSql);
             PreparedStatement transactionPs = con.prepareStatement(transactionSql)) {

            updatePs.setBigDecimal(1, BigDecimal.valueOf(amount));
            updatePs.setLong(2, accountNumber);
            updatePs.setBigDecimal(3, BigDecimal.valueOf(amount));

            int rowsUpdated = updatePs.executeUpdate();

            if (rowsUpdated == 0) {
                con.rollback();
                System.out.println("Account not found or insufficient balance.");
                return false;
            }

            transactionPs.setLong(1, accountNumber);
            transactionPs.setString(2, "WITHDRAWAL");
            transactionPs.setBigDecimal(3, BigDecimal.valueOf(amount));

            transactionPs.executeUpdate();

            con.commit();
            return true;

        } catch (SQLException e) {
            con.rollback();
            throw e;
        }

    } catch (SQLException e) {
        System.out.println("Withdrawal failed: " + e.getMessage());
        return false;
    }
}

public List<Transaction> getTransactionHistory(long accountNumber) {

    List<Transaction> transactions = new ArrayList<>();

    String sql = """
            SELECT transaction_type, amount, transaction_time
            FROM account_transactions
            WHERE account_number = ?
            ORDER BY transaction_time ASC, transaction_id ASC
            """;

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setLong(1, accountNumber);

        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Timestamp timestamp =
                    rs.getTimestamp("transaction_time");

                LocalDateTime dateTime = timestamp.toLocalDateTime();

                Transaction transaction = new Transaction(
                    rs.getString("transaction_type"),
                    rs.getBigDecimal("amount").doubleValue(),
                    dateTime
                );

                transactions.add(transaction);
            }
        }

    } catch (SQLException e) {
        System.out.println(
            "Unable to retrieve transaction history: " + e.getMessage()
        );
    }

    return transactions;
}

}
