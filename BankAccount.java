// =============================================
// BankAccount.java - Base class (OOP: Inheritance)
// =============================================

import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BankAccount {

    // ---- Fields (Encapsulation: private) ----
    private String accountHolder;   // Owner's name
    private String accountNumber;   // e.g. "ACC1001"
    private double balance;         // Current balance
    private ArrayList<Transaction> history; // All transactions

    // Date formatter for timestamps
    private static final DateTimeFormatter FMT =
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    // ---- Constructor ----
    public BankAccount(String accountHolder, String accountNumber, double initialBalance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance       = initialBalance;
        this.history       = new ArrayList<>();
    }

    // ---- Deposit money ----
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        history.add(new Transaction(Transaction.DEPOSIT, amount, now()));
    }

    // ---- Withdraw money ----
    public void withdraw(double amount)
            throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds. Available balance: ₹" + balance);
        }
        balance -= amount;
        history.add(new Transaction(Transaction.WITHDRAWAL, amount, now()));
    }

    // ---- Getters ----
    public String getAccountHolder() { return accountHolder; }
    public String getAccountNumber() { return accountNumber; }
    public double getBalance()        { return balance;       }
    public ArrayList<Transaction> getHistory() { return history; }

    // ---- Helper: current timestamp ----
    private String now() {
        return LocalDateTime.now().format(FMT);
    }
}
