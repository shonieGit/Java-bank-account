 /**
 * SavingsAccount - Implements standard savings account rules
 * Rules: Cannot drop below R0.00
 */
public class SavingsAccount implements BankAccountContract {
    
    private double balance;
    
    /**
     * Creates a SavingsAccount with an initial balance.
     * @param initialBalance The starting balance (must be non-negative)
     * @throws IllegalArgumentException if initial balance is negative
     */
    public SavingsAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.balance = initialBalance;
    }
    
    /**
     * Deposits money into the savings account.
     * @param amount The amount to deposit (must be greater than 0)
     * @throws IllegalArgumentException if amount is invalid
     */
    @Override
    public void deposit(double amount) {
        // Precondition: amount must be greater than 0
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than R0.00");
        }
        double oldBalance = balance;
        balance += amount;
        // Postcondition: balance should be equal to oldBalance + amount
        assert balance == oldBalance + amount : "Balance after deposit is incorrect";
        // Invariant: balance should never be negative
        assert balance >= 0 : "Balance should never be negative";
    }
    
    /**
     * Withdraws money from the savings account.
     * Standard rule: Balance cannot drop below R0.00
     * @param amount The amount to withdraw (must be greater than 0)
     * @throws IllegalArgumentException if amount is invalid or insufficient funds
     */
    @Override
    public void withdraw(double amount) {
        // Precondition: amount must be greater than 0
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than R0.00");
        }
        // Savings account rule: cannot drop below R0.00
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds for withdrawal. Cannot drop below R0.00");
        }
        double oldBalance = balance;
        balance -= amount;
        // Postcondition: balance should be equal to oldBalance - amount
        assert balance == oldBalance - amount : "Balance after withdrawal is incorrect";
        // Invariant: balance should never be negative
        assert balance >= 0 : "Balance should never be negative";
    }
    
    /**
     * Returns the current savings account balance.
     * @return The current balance
     */
    @Override
    public double getBalance() {
        return balance;
    }
}
