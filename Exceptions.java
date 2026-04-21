// =============================================
// Custom Exceptions (Exception Handling)
// =============================================

// Thrown when an invalid amount is entered (e.g. negative or zero)
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

// Thrown when the user tries to withdraw more than their balance
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// Thrown when the user enters a wrong PIN
class WrongPINException extends Exception {
    public WrongPINException(String message) {
        super(message);
    }
}
