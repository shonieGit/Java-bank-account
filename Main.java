import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create account with initial balance of R1000
        BankAccount account = new BankAccount(1000);
        System.out.println("Account created with balance: R" + account.getBalance());

        // Get deposit amount from user
        System.out.print("Enter deposit amount (R): ");
        double depositAmount = scanner.nextDouble();
        try {
            account.deposit(depositAmount);
            System.out.println("Balance after deposit: R" + account.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Get withdrawal amount from user
        System.out.print("Enter withdrawal amount (R): ");
        double withdrawAmount = scanner.nextDouble();
        try {
            account.withdraw(withdrawAmount);
            System.out.println("Balance after withdrawal: R" + account.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            System.out.println("Current balance: R" + account.getBalance());
        }

        scanner.close();
    }
}
