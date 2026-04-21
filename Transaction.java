// =============================================
// Transaction.java - Stores one transaction
// =============================================

public class Transaction {

    // Types of transactions
    public static final String DEPOSIT    = "Deposit";
    public static final String WITHDRAWAL = "Withdrawal";

    private String type;    // "Deposit" or "Withdrawal"
    private double amount;  // How much money
    private String date;    // When it happened

    // Constructor
    public Transaction(String type, double amount, String date) {
        this.type   = type;
        this.amount = amount;
        this.date   = date;
    }

    // Getters
    public String getType()   { return type;   }
    public double getAmount() { return amount; }
    public String getDate()   { return date;   }

    // Nice string for display in the history list
    @Override
    public String toString() {
        return String.format("[%s]  %s  ₹%.2f", date, type, amount);
    }
}
