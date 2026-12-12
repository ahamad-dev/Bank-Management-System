import com.bank.dao.BankDAO;
import com.bank.model.Transaction;

import java.util.List;
import java.time.format.DateTimeFormatter;

public class BankDAOTest {

    public static void main(String[] args) {

        BankDAO dao = new BankDAO();

        long accountNumber = 123456789;

        List<Transaction> transactions =
                dao.getTransactionHistory(accountNumber);

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a");

        System.out.println("Transaction History:");

        for (Transaction transaction : transactions) {

            System.out.println("----------------------");
            System.out.println("Type: " +
                    transaction.getTransactionType());

            System.out.println("Amount: " +
                    transaction.getAmount());

            System.out.println("Date: " +
                    transaction.getDateTime().format(formatter));
        }
    }
}