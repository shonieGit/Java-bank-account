/**
 * CurrentAccount - Implements current account with standard rules
 * Rules: Standard rules (cannot drop below R0.00)
 * Design: Supports custom balance checks for future extension
 */
public class CurrentAccount implements BankAccountContract {
    
    private double balance;
    private double minBalance; // For flexibility in future custom checks
    
    /**
     * Creates a CurrentAccount with an initial balance.
     * @param initialBalance The starting balance (must be non-negative)
     * @throws IllegalArgumentException if initial balance is negative
     */
    public CurrentAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.balance = initialBalance;
        this.minBalance = 0.0; // Standard rule: cannot drop below R0.00
    }
    
    /**
     * Creates a CurrentAccount with custom minimum balance requirement.
     * This allows for extension with custom balance checks in the future.
     * @param initialBalance The starting balance (must be non-negative)
     * @param minBalance The minimum balance allowed (must be non-negative)
     * @throws IllegalArgumentException if balances are invalid
     */
    public CurrentAccount(double initialBalance, double minBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        if (minBalance < 0) {
            throw new IllegalArgumentException("Minimum balance cannot be negative.");
        }
        this.balance = initialBalance;
        this.minBalance = minBalance;
    }
    
    /**
     * Deposits money into the current account.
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
     * Withdraws money from the current account.
     * Standard rule: Balance cannot drop below minimum (R0.00 by default)
     * Future: Can support custom balance checks via minBalance property
     * @param amount The amount to withdraw (must be greater than 0)
     * @throws IllegalArgumentException if amount is invalid or violates balance rule
     */
    @Override
    public void withdraw(double amount) {
        // Precondition: amount must be greater than 0
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than R0.00");
        }
        // Check if withdrawal would violate minimum balance requirement
        if (amount > balance - minBalance) {
            throw new IllegalArgumentException(
                "Insufficient funds for withdrawal. Minimum balance must be maintained at R" + minBalance
            );
        }
        double oldBalance = balance;
        balance -= amount;
        // Postcondition: balance should be equal to oldBalance - amount
        assert balance == oldBalance - amount : "Balance after withdrawal is incorrect";
        // Invariant: balance should never drop below minimum balance
        assert balance >= minBalance : "Balance should never drop below minimum balance";
    }
    
    /**
     * Returns the current account balance.
     * @return The current balance
     */
    @Override
    public double getBalance() {
        return balance;
    }
    
    /**
     * Returns the minimum balance requirement for this account.
     * @return The minimum balance
     */
    public double getMinBalance() {
        return minBalance;
    }
}
