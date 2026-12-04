import java.time.LocalDateTime;


class Transaction {
    private String transactionType;
    private double amount;
    private LocalDateTime dateTime;

    Transaction(String transactionType, double amount) {
        this.transactionType = transactionType;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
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
