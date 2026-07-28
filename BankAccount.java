public class BankAccount{

    private double balance;

    public BankAccount(double initialBalance) {

        // Check if the initial balance is negative
      if(initialBalance < 0) {
        throw new IllegalArgumentException("Initial balance cannot be negative.");
      }
      this.balance = initialBalance;
    }
    // Method to deposit money into the account
    public void deposit(double amount) {
        // Precondition: amount must be greater than 0
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than R0.00");
        }
        double oldBalance = balance;
        balance += amount;
        //postcondition: balance should be equal to oldBalance + amount
        assert balance == oldBalance + amount : "Balance after deposit is incorrect";
        
        //invariant: balance should never be negative
        assert balance >= 0 : "Balance should never be negative";

    }
    //withdraw method to withdraw money from the account
    public void withdraw(double amount) {
        // Precondition: amount must be greater than 0 and less than or equal to balance
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than R0.00");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds for withdrawal.");
        }
        double oldBalance = balance;
        balance -= amount;
        //postcondition: balance should be equal to oldBalance - amount
        assert balance == oldBalance - amount : "Balance after withdrawal is incorrect";
        
        //invariant: balance should never be negative
        assert balance >= 0 : "Balance should never be negative";


    }
    public double getBalance() {
        return balance;
    }

}