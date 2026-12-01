
public class Transaction {

    private TransactionType type;
    private double amount;
    private double balanceAfter;
    private String description;

    public Transaction(TransactionType type,
                       double amount,
                       double balanceAfter,
                       String description) {

        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.description = description;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return String.format(
            "%-12s | Amount: %10.2f | Balance: %10.2f | %s",
            type,
            amount,
            balanceAfter,
            description
        );
    }
}
