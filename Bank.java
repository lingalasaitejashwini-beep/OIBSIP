import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts = new ArrayList<>();

    private ArrayList<Transaction> transactions = new ArrayList<>();

    public Bank() {
        accounts.add(new Account("user123", 1234, 10000));
    }

    public Account login(String userId, int pin) {

        for (Account account : accounts) {

            if (account.getUserId().equals(userId)
                    && account.checkPin(pin)) {
                return account;
            }
        }

        return null;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void showHistory() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }
}