
public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 500.0;

    // Constructor
    public SavingsAccount(String holderName, double openingBalance)
            throws InvalidAmountException {

        super("SAV", holderName, openingBalance);

        if (openingBalance < MIN_BALANCE) {
            throw new InvalidAmountException(
                "Savings account needs a minimum opening balance of "
                + MIN_BALANCE
            );
        }
    }

    // Method overriding
    @Override
    public String getAccountType() {
        return "Savings";
    }

    // Withdrawal validation
    @Override
    protected void checkWithdrawalAllowed(double amount)
            throws InsufficientBalanceException {

        if (getBalance() - amount < MIN_BALANCE) {

            throw new InsufficientBalanceException(
                "Insufficient balance. Savings account must maintain a minimum of "
                + MIN_BALANCE
                + ". Available to withdraw: "
                + Math.max(0, getBalance() - MIN_BALANCE)
            );
        }
    }
}
