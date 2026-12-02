
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account = new Account("Dharshini", 1234, 5000);
        ATM atm = new ATM(account);

        System.out.println("===== WELCOME TO ATM =====");

        System.out.print("Enter your PIN: ");
        int pin = sc.nextInt();

        if (atm.login(pin)) {

            System.out.println("\nLogin Successful!");

            int choice;

            do {
                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transaction History");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        atm.checkBalance();
                        break;

                    case 2:
                        System.out.print("Enter deposit amount: ");
                        double deposit = sc.nextDouble();
                        atm.deposit(deposit);
                        break;

                    case 3:
                        System.out.print("Enter withdrawal amount: ");
                        double withdraw = sc.nextDouble();
                        atm.withdraw(withdraw);
                        break;

                    case 4:
                        atm.showTransactions();
                        break;

                    case 5:
                        System.out.println("Thank you for using our ATM!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

        } else {
            System.out.println("Incorrect PIN! Login Failed.");
        }

        sc.close();
    }
}
