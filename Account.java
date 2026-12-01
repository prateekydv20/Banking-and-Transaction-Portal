
import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    private static int counter = 1000;

    private String accountNumber;
    private String holderName;
    private double balance;
    private List<Transaction> history = new ArrayList<>();

    // Constructor
    public Account(String prefix, String holderName,
                   double openingBalance) throws InvalidAmountException {

        if (holderName == null || holderName.trim().isEmpty()) {
            throw new InvalidAmountException(
                "Account holder name cannot be empty."
            );
        }

        if (!Double.isFinite(openingBalance) || openingBalance < 0) {
            throw new InvalidAmountException(
                "Opening balance must be a valid non-negative number."
            );
        }

        this.accountNumber = prefix + (++counter);
        this.holderName = holderName.trim();
        this.balance = openingBalance;

        if (openingBalance > 0) {
            history.add(new Transaction(
                TransactionType.DEPOSIT,
                openingBalance,
                balance,
                "Opening balance"
            ));
        }
    }

    // Abstract methods
    public abstract String getAccountType();

    protected abstract void checkWithdrawalAllowed(double amount)
            throws InsufficientBalanceException;

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Amount validation
    private void validateAmount(double amount)
            throws InvalidAmountException {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new InvalidAmountException(
                "Amount must be a valid positive number."
            );
        }
    }

    // Deposit
    public void deposit(double amount)
            throws InvalidAmountException {

        validateAmount(amount);

        balance += amount;

        history.add(new Transaction(
            TransactionType.DEPOSIT,
            amount,
            balance,
            "Cash deposit"
        ));
    }

    // Withdrawal
    public void withdraw(double amount)
            throws InvalidAmountException,
                   InsufficientBalanceException {

        validateAmount(amount);
        checkWithdrawalAllowed(amount);

        balance -= amount;

        history.add(new Transaction(
            TransactionType.WITHDRAWAL,
            amount,
            balance,
            "Cash withdrawal"
        ));
    }

    // Transfer
 
public void transfer(Account receiver, double amount)
        throws InvalidAmountException,
               InsufficientBalanceException {

    validateAmount(amount);

    if (receiver == null) {
        throw new IllegalArgumentException(
            "Receiver account cannot be null."
        );
    }

    // Prevent transfer if available balance is insufficient
    if (amount > this.balance) {
        throw new InsufficientBalanceException(
            "Money cannot be transferred due to insufficient balance."
        );
    }

    try {
        checkWithdrawalAllowed(amount);
    } catch (InsufficientBalanceException e) {
        throw new InsufficientBalanceException(
            "Money cannot be transferred due to insufficient balance."
        );
    }

    this.balance -= amount;

    this.history.add(new Transaction(
        TransactionType.TRANSFER_OUT,
        amount,
        this.balance,
        "Transfer to " + receiver.accountNumber
    ));

    receiver.balance += amount;

    receiver.history.add(new Transaction(
        TransactionType.TRANSFER_IN,
        amount,
        receiver.balance,
        "Transfer from " + this.accountNumber
    ));
}


    // Transaction history
    public void showTransactionHistory() {

        System.out.println(
            "\n--- Transaction History: " + accountNumber + " ---"
        );

        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : history) {
                System.out.println(t);
            }
        }
    }

    // Display account details
    @Override
    public String toString() {

        return String.format(
            "%-8s | %-8s | %-20s | Balance: %10.2f",
            accountNumber,
            getAccountType(),
            holderName,
            balance
        );
    }
}
