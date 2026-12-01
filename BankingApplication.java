
import java.util.List;
import java.util.Scanner;

public class BankingApplication {

    private final Scanner sc = new Scanner(System.in);
    private final Bank bank = new Bank();

    // Starting the application
    public void start() {

        System.out.println("===== BANKING & TRANSACTIONS PORTAL =====");

        boolean running = true;

        while (running) {

            showMenu();

            int choice = readInt("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        createSavings();
                        break;

                    case 2:
                        createCurrent();
                        break;

                    case 3:
                        deposit();
                        break;

                    case 4:
                        withdraw();
                        break;

                    case 5:
                        transfer();
                        break;

                    case 6:
                        showHistory();
                        break;

                    case 7:
                        showAccounts();
                        break;

                    case 0:
                        running = false;
                        System.out.println(
                            "Thank you for using the Banking Portal. Goodbye!"
                        );
                        break;

                    default:
                        System.out.println(
                            "Invalid choice. Please try again."
                        );
                }

            } catch (InsufficientBalanceException |
                     InvalidAmountException |
                     AccountNotFoundException e) {

                System.out.println("ERROR: " + e.getMessage());
            }
        }

        sc.close();
    }

    // Display menu
    private void showMenu() {

        System.out.println("\n1. Create Savings Account");
        System.out.println("2. Create Current Account");
        System.out.println("3. Deposit Money");
        System.out.println("4. Withdraw Money");
        System.out.println("5. Transfer Money");
        System.out.println("6. View Transaction History");
        System.out.println("7. View All Accounts");
        System.out.println("0. Exit");
    }

    // Create savings account
    private void createSavings() throws InvalidAmountException {

        String name = readString("Enter holder name: ");

        double opening = readDouble("Enter opening balance: ");

        Account acc = bank.createSavingsAccount(name, opening);

        System.out.println(
            "Savings account created. Account number: "
            + acc.getAccountNumber()
        );
    }

    // Create current account
    private void createCurrent() throws InvalidAmountException {

        String name = readString("Enter holder name: ");

        double opening = readDouble("Enter opening balance: ");

        Account acc = bank.createCurrentAccount(name, opening);

        System.out.println(
            "Current account created. Account number: "
            + acc.getAccountNumber()
        );
    }

    // Deposit money
    private void deposit()
            throws AccountNotFoundException, InvalidAmountException {

        Account acc = bank.findAccount(
            readString("Enter account number: ")
        );

        double amount = readDouble("Enter amount to deposit: ");

        acc.deposit(amount);

        System.out.println(
            "Deposit successful. New balance: " + acc.getBalance()
        );
    }

    // Withdraw money
    private void withdraw()
            throws AccountNotFoundException,
                   InvalidAmountException,
                   InsufficientBalanceException {

        Account acc = bank.findAccount(
            readString("Enter account number: ")
        );

        double amount = readDouble("Enter amount to withdraw: ");

        acc.withdraw(amount);

        System.out.println(
            "Withdrawal successful. New balance: " + acc.getBalance()
        );
    }

    // Transfer money
    private void transfer()
            throws AccountNotFoundException,
                   InvalidAmountException,
                   InsufficientBalanceException {

        Account from = bank.findAccount(
            readString("Enter your account number: ")
        );

        Account to = bank.findAccount(
            readString("Enter receiver account number: ")
        );

        if (from == to) {
            throw new InvalidAmountException(
                "Cannot transfer to the same account."
            );
        }

        double amount = readDouble("Enter amount to transfer: ");

        from.transfer(to, amount);

        System.out.println(
            "Transfer successful. Your new balance: "
            + from.getBalance()
        );
    }

    // Display transaction history
    private void showHistory() throws AccountNotFoundException {

        Account acc = bank.findAccount(
            readString("Enter account number: ")
        );

        acc.showTransactionHistory();
    }

    // Display all accounts
    private void showAccounts() {

        List<Account> list = bank.getAllAccounts();

        if (list.isEmpty()) {

            System.out.println("No accounts created yet.");
            return;
        }

        System.out.println("\n--- All Accounts ---");

        for (Account a : list) {
            System.out.println(a);
        }
    }

    // Read string input
    private String readString(String prompt) {

        System.out.print(prompt);

        return sc.nextLine();
    }

    // Read integer input
    private int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);

            try {

                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println(
                    "Please enter a valid whole number."
                );
            }
        }
    }

    // Read decimal input
    private double readDouble(String prompt) {

        while (true) {

            System.out.print(prompt);

            try {

                return Double.parseDouble(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println(
                    "Please enter a valid amount."
                );
            }
        }
    }
}
