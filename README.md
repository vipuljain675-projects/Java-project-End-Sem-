# 🏦 JavaBank ATM System
## Java Second Semester Midterm Project

---

## 📁 Project Files

| File | Purpose |
|------|---------|
| `Main.java` | Entry point — runs the app |
| `BankAccount.java` | Base class (Encapsulation + core logic) |
| `SavingsAccount.java` | Subclass (Inheritance + Polymorphism) |
| `Transaction.java` | Stores deposit/withdrawal records |
| `Exceptions.java` | 3 custom exceptions |
| `ATMApp.java` | Full Swing GUI application |

---

## ▶️ How to Compile & Run

### Step 1 — Open terminal in the BankSystem folder

### Step 2 — Compile all files
```
javac *.java
```

### Step 3 — Run
```
java Main
```

### Login Credentials (Demo)
- **Account Number:** ACC1001
- **PIN:** 1234

---

## ✅ Features
1. **Login Screen** — PIN authentication with 3-attempt block
2. **Check Balance** — Shows current balance + annual interest
3. **Deposit** — Add money to account
4. **Withdraw** — Remove money (with insufficient funds check)
5. **Transaction History** — List of all deposits and withdrawals
6. **Logout** — Returns to login screen

---

## 📚 OOP Concepts Covered

### 1. Encapsulation
- In `BankAccount.java`, all fields (balance, accountHolder, etc.) are `private`
- Accessed only through public getter methods

### 2. Inheritance
- `SavingsAccount` **extends** `BankAccount`
- Inherits deposit(), withdraw(), getBalance() from parent
- Adds its own `calculateInterest()` method
- Uses `super()` to call parent constructor

### 3. Polymorphism
- `SavingsAccount` **overrides** `toString()` from parent class
- Same method name, different behavior

### 4. Exception Handling
Three custom exceptions in `Exceptions.java`:
- `InvalidAmountException` — negative or zero amount entered
- `InsufficientFundsException` — withdrawal exceeds balance
- `WrongPINException` — incorrect PIN at login

All exceptions are caught with `try-catch` blocks in `ATMApp.java`

### 5. GUI (Swing)
- `JFrame` — main window
- `CardLayout` — switching between screens
- `JPanel`, `JButton`, `JTextField`, `JPasswordField`, `JLabel`, `JList`, `JScrollPane`
- `ActionListener` — button click events

---

## 🎨 Screenshots (Screens)
1. Login Screen
2. Main Menu
3. Check Balance (shows interest too)
4. Deposit
5. Withdraw
6. Transaction History
