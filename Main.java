import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bank Account Management System ===\n");
        
        // Demonstrate Savings Account
        System.out.println("--- Savings Account ---");
        BankAccountContract savingsAccount = new SavingsAccount(1000);
        demonstrateAccount(scanner, savingsAccount, "Savings Account");
        
        System.out.println("\n--- Current Account ---");
        // Demonstrate Current Account with standard rules
        BankAccountContract currentAccount = new CurrentAccount(1000);
        demonstrateAccount(scanner, currentAccount, "Current Account");
        
        scanner.close();
    }
    
    /**
     * Demonstrates account operations (deposit and withdrawal)
     * @param scanner The Scanner object for user input
     * @param account The account to demonstrate (follows BankAccountContract)
     * @param accountType The type of account being demonstrated
     */
    private static void demonstrateAccount(Scanner scanner, BankAccountContract account, String accountType) {
        System.out.println("Account type: " + accountType);
        System.out.println("Account created with balance: R" + String.format("%.2f", account.getBalance()));

        // Get deposit amount from user
        System.out.print("Enter deposit amount (R): ");
        double depositAmount = scanner.nextDouble();
        try {
            account.deposit(depositAmount);
            System.out.println("Balance after deposit: R" + String.format("%.2f", account.getBalance()));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Get withdrawal amount from user
        System.out.print("Enter withdrawal amount (R): ");
        double withdrawAmount = scanner.nextDouble();
        try {
            account.withdraw(withdrawAmount);
            System.out.println("Balance after withdrawal: R" + String.format("%.2f", account.getBalance()));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Current balance: R" + String.format("%.2f", account.getBalance()));
        }
    }
}
