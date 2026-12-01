
public class CurrentAccount extends Account {

    private static final double OVERDRAFT_LIMIT = 5000.0;

    // Constructor
    public CurrentAccount(String holderName, double openingBalance)
            throws InvalidAmountException {

        super("CUR", holderName, openingBalance);
    }

    // Method overriding
    @Override
    public String getAccountType() {
        return "Current";
    }

    // Withdrawal validation
    @Override
    protected void checkWithdrawalAllowed(double amount)
            throws InsufficientBalanceException {

        if (getBalance() - amount < -OVERDRAFT_LIMIT) {

            throw new InsufficientBalanceException(
                "Insufficient balance. Overdraft limit of "
                + OVERDRAFT_LIMIT
                + " exceeded. Available to withdraw: "
                + (getBalance() + OVERDRAFT_LIMIT)
            );
        }
    }
}
