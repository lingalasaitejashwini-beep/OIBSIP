import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner sc;

    public ATM() {
        bank = new Bank();
        sc = new Scanner(System.in);
    }

    public void start() {

        int attempts = 0;
        Account account = null;

        while (attempts < 3) {

            System.out.print("Enter User ID: ");
            String userId = sc.next();

            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            account = bank.login(userId, pin);

            if (account != null) {
                System.out.println("Login Successful!");
                break;
            } else {
                attempts++;
                System.out.println("Invalid User ID or PIN!");
            }
        }

        if (account == null) {
            System.out.println("Access Denied!");
            return;
        }

        showMenu(account);
    }

    private void showMenu(Account account) {

        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    bank.showHistory();
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double withdrawAmount = sc.nextDouble();

                    if (account.withdraw(withdrawAmount)) {
                        bank.addTransaction(
                            new Transaction("Withdraw", withdrawAmount));
                        System.out.println("Withdrawal Successful!");
                    } else {
                        System.out.println("Insufficient Funds or Invalid Amount!");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount: ");
                    double depositAmount = sc.nextDouble();

                    if (depositAmount > 0) {
                        account.deposit(depositAmount);
                        bank.addTransaction(
                            new Transaction("Deposit", depositAmount));
                        System.out.println("Deposit Successful!");
                    } else {
                        System.out.println("Invalid Amount!");
                    }
                    break;

                case 4:
                    System.out.println("Transfer feature will be added next.");
                    break;

                case 5:
                    System.out.println("Thank you for using our ATM!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }
}