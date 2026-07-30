# Java Bank Account (Interface Refactor)

This is a Java console project that demonstrates basic bank account operations using an interface-based design.

## Architecture

The project uses `BankAccountContract` to define shared behavior:
- `deposit(double amount)`
- `withdraw(double amount)`
- `getBalance()`

Account types implement this contract, which allows polymorphic handling in `Main.java`.

## Project Files

- `Main.java`: Entry point; demonstrates account operations using the interface type.
- `BankAccountContract.java`: Interface that defines required account behavior.
- `SavingsAccount.java`: Savings account implementation (cannot drop below R0.00).
- `CurrentAccount.java`: Current account implementation with configurable minimum balance (default R0.00).
- `BankAccount.java`: Legacy/base standalone account class (still in repo for reference).

## Features

- Starts accounts with an initial balance of R1000.00 in the demo.
- Deposits and withdrawals for both Savings and Current accounts.
- Input validation for:
	- non-positive deposit amounts
	- non-positive withdrawal amounts
	- withdrawals that violate balance rules
- Uses assertions for simple postcondition/invariant checks in account implementations.

## Current Account Rule

`CurrentAccount` supports two constructors:

- `CurrentAccount(double initialBalance)`
- `CurrentAccount(double initialBalance, double minBalance)`

By default, minimum balance is R0.00. Custom minimum balance support is included for extension.

## How to Run

From PowerShell in this folder:

```powershell
javac *.java
java Main
```

## Example Flow

1. Savings account is created and prompts for deposit and withdrawal.
2. Current account is created and prompts for deposit and withdrawal.
3. Balance updates and validation errors are printed in the console.
