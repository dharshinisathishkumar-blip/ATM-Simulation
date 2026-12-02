
import java.util.ArrayList;

public class ATM {

    private Account account;
    private ArrayList<Transaction> transactions;

    public ATM(Account account) {
        this.account = account;
        this.transactions = new ArrayList<>();

        account.setBalance(FileHandler.loadBalance());

        for (String record : FileHandler.loadTransactions()) {
            System.out.println("Previous Transaction: " + record);
        }
    }

    public boolean login(int pin) {
        return account.validatePin(pin);
    }

    public void checkBalance() {
        System.out.println("Available Balance: Rs. " + account.getBalance());
    }

    public void deposit(double amount) {
        if (amount > 0) {
            account.deposit(amount);

            FileHandler.saveBalance(account.getBalance());

            Transaction t = new Transaction("Deposit", amount);
            transactions.add(t);
            FileHandler.saveTransaction(t.toString());

        } else {
            System.out.println("Enter a valid amount!");
        }
    }

    public void withdraw(double amount) {
        if (account.withdraw(amount)) {

            FileHandler.saveBalance(account.getBalance());

            Transaction t = new Transaction("Withdrawal", amount);
            transactions.add(t);
            FileHandler.saveTransaction(t.toString());
        }
    }

    public void showTransactions() {
        System.out.println("\n----- Transaction History -----");

        ArrayList<String> history = FileHandler.loadTransactions();

        if (history.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (String record : history) {
                System.out.println(record);
            }
        }
    }
}
