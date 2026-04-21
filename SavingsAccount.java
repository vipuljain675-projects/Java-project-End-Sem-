// =============================================
// SavingsAccount.java - Subclass (OOP: Inheritance + Polymorphism)
// =============================================

public class SavingsAccount extends BankAccount {

    private double interestRate; // e.g. 0.04 = 4%

    // Constructor calls parent constructor using super()
    public SavingsAccount(String accountHolder, String accountNumber,
                          double initialBalance, double interestRate) {
        super(accountHolder, accountNumber, initialBalance); // call BankAccount constructor
        this.interestRate = interestRate;
    }

    // Extra feature specific to SavingsAccount
    public double calculateInterest() {
        return getBalance() * interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    // Override: adds account type label (Polymorphism)
    @Override
    public String toString() {
        return "Savings Account | " + getAccountHolder()
             + " | Balance: ₹" + getBalance();
    }
}
