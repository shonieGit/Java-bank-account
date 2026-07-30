/**
 * BankAccountContract - Defines the core banking contract
 * All account types must implement this interface to ensure consistent behavior.
 */
public interface BankAccountContract {
    
    /**
     * Deposits money into the account.
     * @param amount The amount to deposit (must be greater than 0)
     * @throws IllegalArgumentException if amount is invalid
     */
    void deposit(double amount);
    
    /**
     * Withdraws money from the account.
     * @param amount The amount to withdraw (must be greater than 0)
     * @throws IllegalArgumentException if amount is invalid or insufficient funds
     */
    void withdraw(double amount);
    
    /**
     * Returns the current account balance.
     * @return The current balance
     */
    double getBalance();
}
