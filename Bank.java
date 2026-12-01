
import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts = new ArrayList<>();

    // Create Savings Account
    public Account createSavingsAccount(
            String name, double openingBalance)
            throws InvalidAmountException {

        Account acc = new SavingsAccount(name, openingBalance);

        accounts.add(acc);

        return acc;
    }

    // Create Current Account
    public Account createCurrentAccount(
            String name, double openingBalance)
            throws InvalidAmountException {

        Account acc = new CurrentAccount(name, openingBalance);

        accounts.add(acc);

        return acc;
    }

    // Find Account
    public Account findAccount(String accountNumber)
            throws AccountNotFoundException {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new AccountNotFoundException(
                "Account number cannot be empty."
            );
        }

        for (Account acc : accounts) {

            if (acc.getAccountNumber().equalsIgnoreCase(
                    accountNumber.trim())) {

                return acc;
            }
        }

        throw new AccountNotFoundException(
            "Account not found: " + accountNumber
        );
    }

    // Get all accounts
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts);
    }
}
