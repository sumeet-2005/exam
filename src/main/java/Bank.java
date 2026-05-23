import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(0.0, 0.0);
        try (Scanner s = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n1) Deposit  2) Withdraw  3) Balance  4) Exit");
                System.out.print("Choice: ");
                int c = s.nextInt();

                if (c == 4) break;

                if (c == 1) {
                    System.out.print("Deposit amount: ");
                    double a = s.nextDouble();
                    if (account.deposit(a)) System.out.println("Deposited.");
                    else System.out.println("Amount must be > 0.");
                } else if (c == 2) {
                    System.out.print("Withdraw amount: ");
                    double a = s.nextDouble();
                    if (account.withdraw(a)) System.out.println("Withdrawn.");
                    else System.out.println("Invalid amount or insufficient balance.");
                } else if (c == 3) {
                    System.out.printf("Current balance: %.2f\n", account.getBalance());
                } else {
                    System.out.println("Invalid choice.");
                }
            }
        }
        System.out.println("Goodbye.");
    }
}