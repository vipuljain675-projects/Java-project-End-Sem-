// =============================================
// ATMApp.java - Swing GUI (Main Application)
// =============================================

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class ATMApp {

    // ---- Colors & Fonts (consistent theme) ----
    private static final Color BG_DARK    = new Color(15, 23, 42);      // dark navy
    private static final Color BG_CARD    = new Color(30, 41, 59);      // card bg
    private static final Color ACCENT     = new Color(56, 189, 248);    // sky blue
    private static final Color ACCENT2    = new Color(99, 102, 241);    // indigo
    private static final Color TEXT_WHITE = Color.WHITE;
    private static final Color TEXT_GRAY  = new Color(148, 163, 184);
    private static final Color GREEN      = new Color(74, 222, 128);
    private static final Color RED        = new Color(248, 113, 113);

    private static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD, 26);
    private static final Font FONT_LABEL  = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_BOLD   = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_SMALL  = new Font("Segoe UI", Font.PLAIN, 12);

    // ---- App State ----
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    // Demo account (PIN: 1234)
    private SavingsAccount account;
    private final String CORRECT_PIN = "1234";
    private int loginAttempts = 0;

    // ---- Constructor: build and show ----
    public ATMApp() {
        account = new SavingsAccount("Rahul Sharma", "ACC1001", 25000.00, 0.04);

        frame = new JFrame("Java Bank ATM System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(480, 600);
        frame.setLocationRelativeTo(null); // center on screen
        frame.setResizable(false);

        cardLayout = new CardLayout();
        mainPanel  = new JPanel(cardLayout);
        mainPanel.setBackground(BG_DARK);

        // Add all screens
        mainPanel.add(buildLoginScreen(),   "LOGIN");
        mainPanel.add(buildMenuScreen(),    "MENU");
        mainPanel.add(buildBalanceScreen(), "BALANCE");
        mainPanel.add(buildDepositScreen(), "DEPOSIT");
        mainPanel.add(buildWithdrawScreen(),"WITHDRAW");
        mainPanel.add(buildHistoryScreen(), "HISTORY");

        frame.add(mainPanel);
        cardLayout.show(mainPanel, "LOGIN");
        frame.setVisible(true);
    }

    // =========================================================
    // SCREEN 1 — LOGIN
    // =========================================================
    private JPanel buildLoginScreen() {
        JPanel panel = darkPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 0, 8, 0);
        g.gridx = 0; g.fill = GridBagConstraints.HORIZONTAL;

        // Bank logo / title
        JLabel logo = new JLabel("🏦  JavaBank ATM", SwingConstants.CENTER);
        logo.setFont(FONT_TITLE);
        logo.setForeground(ACCENT);
        g.gridy = 0;
        panel.add(logo, g);

        JLabel sub = new JLabel("Secure Banking System", SwingConstants.CENTER);
        sub.setFont(FONT_SMALL);
        sub.setForeground(TEXT_GRAY);
        g.gridy = 1;
        panel.add(sub, g);

        // Spacer
        g.gridy = 2;
        panel.add(Box.createVerticalStrut(20), g);

        // Card panel for login form
        JPanel card = cardPanel();
        card.setLayout(new GridBagLayout());
        GridBagConstraints cg = new GridBagConstraints();
        cg.insets = new Insets(6, 10, 6, 10);
        cg.fill = GridBagConstraints.HORIZONTAL;

        JLabel accLabel = styledLabel("Account Number");
        cg.gridx = 0; cg.gridy = 0; card.add(accLabel, cg);

        JTextField accField = styledTextField();
        accField.setText("ACC1001");
        cg.gridy = 1; card.add(accField, cg);

        JLabel pinLabel = styledLabel("PIN");
        cg.gridy = 2; card.add(pinLabel, cg);

        JPasswordField pinField = new JPasswordField();
        styleTextField(pinField);
        cg.gridy = 3; card.add(pinField, cg);

        JLabel msgLabel = new JLabel(" ", SwingConstants.CENTER);
        msgLabel.setFont(FONT_SMALL);
        msgLabel.setForeground(RED);
        cg.gridy = 4; card.add(msgLabel, cg);

        JButton loginBtn = styledButton("LOGIN", ACCENT2);
        cg.gridy = 5; card.add(loginBtn, cg);

        // Demo hint
        JLabel hint = new JLabel("Demo PIN: 1234", SwingConstants.CENTER);
        hint.setFont(FONT_SMALL);
        hint.setForeground(TEXT_GRAY);
        cg.gridy = 6; card.add(hint, cg);

        g.gridy = 3;
        panel.add(card, g);

        // ---- Login action ----
        loginBtn.addActionListener(e -> {
            String enteredPin = new String(pinField.getPassword());
            try {
                if (!accField.getText().trim().equals(account.getAccountNumber())) {
                    throw new WrongPINException("Account not found.");
                }
                if (!enteredPin.equals(CORRECT_PIN)) {
                    loginAttempts++;
                    if (loginAttempts >= 3) {
                        JOptionPane.showMessageDialog(frame,
                            "Too many failed attempts. Card blocked!",
                            "Blocked", JOptionPane.ERROR_MESSAGE);
                        System.exit(0);
                    }
                    throw new WrongPINException("Wrong PIN! Attempt " + loginAttempts + "/3");
                }
                // Success
                loginAttempts = 0;
                pinField.setText("");
                msgLabel.setText(" ");
                refreshMenuScreen();
                cardLayout.show(mainPanel, "MENU");

            } catch (WrongPINException ex) {
                msgLabel.setText(ex.getMessage());
            }
        });

        return panel;
    }

    // =========================================================
    // SCREEN 2 — MAIN MENU
    // =========================================================
    private JLabel welcomeLabel;

    private JPanel buildMenuScreen() {
        JPanel panel = darkPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 20, 8, 20);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0;

        JLabel title = new JLabel("🏦  JavaBank ATM", SwingConstants.CENTER);
        title.setFont(FONT_TITLE);
        title.setForeground(ACCENT);
        g.gridy = 0;
        panel.add(title, g);

        welcomeLabel = new JLabel("Welcome!", SwingConstants.CENTER);
        welcomeLabel.setFont(FONT_BOLD);
        welcomeLabel.setForeground(TEXT_WHITE);
        g.gridy = 1;
        panel.add(welcomeLabel, g);

        g.gridy = 2;
        panel.add(Box.createVerticalStrut(10), g);

        // Menu buttons
        String[][] buttons = {
            {"💰  Check Balance",       "BALANCE"},
            {"⬆️   Deposit Money",       "DEPOSIT"},
            {"⬇️   Withdraw Money",      "WITHDRAW"},
            {"📋  Transaction History", "HISTORY"},
        };

        for (int i = 0; i < buttons.length; i++) {
            JButton btn = styledButton(buttons[i][0], BG_CARD);
            btn.setFont(FONT_BOLD);
            btn.setBorder(BorderFactory.createLineBorder(ACCENT, 1));
            final String screen = buttons[i][1];
            btn.addActionListener(e -> {
                refreshScreen(screen);
                cardLayout.show(mainPanel, screen);
            });
            g.gridy = 3 + i;
            panel.add(btn, g);
        }

        // Logout
        JButton logout = styledButton("🔒  Logout", new Color(127, 29, 29));
        logout.addActionListener(e -> cardLayout.show(mainPanel, "LOGIN"));
        g.gridy = 7;
        panel.add(logout, g);

        return panel;
    }

    private void refreshMenuScreen() {
        welcomeLabel.setText("Welcome, " + account.getAccountHolder() + "!");
    }

    // =========================================================
    // SCREEN 3 — BALANCE
    // =========================================================
    private JLabel balanceValueLabel;
    private JLabel interestLabel;

    private JPanel buildBalanceScreen() {
        JPanel panel = darkPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 30, 10, 30);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0;

        JLabel title = titleLabel("💰 Account Balance");
        g.gridy = 0; panel.add(title, g);

        JPanel card = cardPanel();
        card.setLayout(new GridBagLayout());
        GridBagConstraints cg = new GridBagConstraints();
        cg.insets = new Insets(8, 20, 8, 20);
        cg.fill = GridBagConstraints.HORIZONTAL; cg.gridx = 0;

        JLabel accNum = new JLabel("Account: " + account.getAccountNumber(), SwingConstants.CENTER);
        accNum.setFont(FONT_SMALL); accNum.setForeground(TEXT_GRAY);
        cg.gridy = 0; card.add(accNum, cg);

        JLabel holderName = new JLabel(account.getAccountHolder(), SwingConstants.CENTER);
        holderName.setFont(FONT_BOLD); holderName.setForeground(TEXT_WHITE);
        cg.gridy = 1; card.add(holderName, cg);

        JLabel balLabel = new JLabel("Current Balance", SwingConstants.CENTER);
        balLabel.setFont(FONT_LABEL); balLabel.setForeground(TEXT_GRAY);
        cg.gridy = 2; card.add(balLabel, cg);

        balanceValueLabel = new JLabel("₹0.00", SwingConstants.CENTER);
        balanceValueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        balanceValueLabel.setForeground(GREEN);
        cg.gridy = 3; card.add(balanceValueLabel, cg);

        interestLabel = new JLabel("", SwingConstants.CENTER);
        interestLabel.setFont(FONT_SMALL); interestLabel.setForeground(ACCENT);
        cg.gridy = 4; card.add(interestLabel, cg);

        g.gridy = 1; panel.add(card, g);

        g.gridy = 2; panel.add(backButton(), g);
        return panel;
    }

    // =========================================================
    // SCREEN 4 — DEPOSIT
    // =========================================================
    private JPanel buildDepositScreen() {
        JPanel panel = darkPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints g = gbc();

        g.gridy = 0; panel.add(titleLabel("⬆️ Deposit Money"), g);

        JPanel card = cardPanel();
        card.setLayout(new GridBagLayout());
        GridBagConstraints cg = gbc();

        cg.gridy = 0; card.add(styledLabel("Enter Amount (₹)"), cg);
        JTextField amtField = styledTextField();
        cg.gridy = 1; card.add(amtField, cg);

        JLabel msg = msgLabel();
        cg.gridy = 2; card.add(msg, cg);

        JButton btn = styledButton("DEPOSIT", GREEN.darker().darker());
        cg.gridy = 3; card.add(btn, cg);

        g.gridy = 1; panel.add(card, g);
        g.gridy = 2; panel.add(backButton(), g);

        btn.addActionListener(e -> {
            try {
                double amount = parseAmount(amtField.getText());
                account.deposit(amount);
                msg.setForeground(GREEN);
                msg.setText("✅ Deposited ₹" + String.format("%.2f", amount) + " successfully!");
                amtField.setText("");
            } catch (InvalidAmountException | NumberFormatException ex) {
                msg.setForeground(RED);
                msg.setText("❌ " + ex.getMessage());
            }
        });

        return panel;
    }

    // =========================================================
    // SCREEN 5 — WITHDRAW
    // =========================================================
    private JPanel buildWithdrawScreen() {
        JPanel panel = darkPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints g = gbc();

        g.gridy = 0; panel.add(titleLabel("⬇️ Withdraw Money"), g);

        JPanel card = cardPanel();
        card.setLayout(new GridBagLayout());
        GridBagConstraints cg = gbc();

        cg.gridy = 0; card.add(styledLabel("Enter Amount (₹)"), cg);
        JTextField amtField = styledTextField();
        cg.gridy = 1; card.add(amtField, cg);

        JLabel msg = msgLabel();
        cg.gridy = 2; card.add(msg, cg);

        JButton btn = styledButton("WITHDRAW", RED.darker().darker());
        cg.gridy = 3; card.add(btn, cg);

        g.gridy = 1; panel.add(card, g);
        g.gridy = 2; panel.add(backButton(), g);

        btn.addActionListener(e -> {
            try {
                double amount = parseAmount(amtField.getText());
                account.withdraw(amount);
                msg.setForeground(GREEN);
                msg.setText("✅ Withdrawn ₹" + String.format("%.2f", amount) + " successfully!");
                amtField.setText("");
            } catch (InvalidAmountException | InsufficientFundsException ex) {
                msg.setForeground(RED);
                msg.setText("❌ " + ex.getMessage());
            } catch (NumberFormatException ex) {
                msg.setForeground(RED);
                msg.setText("❌ Please enter a valid number.");
            }
        });

        return panel;
    }

    // =========================================================
    // SCREEN 6 — TRANSACTION HISTORY
    // =========================================================
    private DefaultListModel<String> historyModel;

    private JPanel buildHistoryScreen() {
        JPanel panel = darkPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints g = gbc();

        g.gridy = 0; panel.add(titleLabel("📋 Transaction History"), g);

        historyModel = new DefaultListModel<>();
        JList<String> list = new JList<>(historyModel);
        list.setBackground(BG_CARD);
        list.setForeground(TEXT_WHITE);
        list.setFont(FONT_SMALL);
        list.setBorder(new EmptyBorder(10, 10, 10, 10));
        list.setSelectionBackground(ACCENT2);

        JScrollPane scroll = new JScrollPane(list);
        scroll.setPreferredSize(new Dimension(380, 300));
        scroll.setBorder(BorderFactory.createLineBorder(ACCENT, 1));
        scroll.getViewport().setBackground(BG_CARD);

        g.gridy = 1; panel.add(scroll, g);
        g.gridy = 2; panel.add(backButton(), g);

        return panel;
    }

    // =========================================================
    // HELPERS — refresh dynamic screens before showing
    // =========================================================
    private void refreshScreen(String name) {
        if (name.equals("BALANCE")) {
            balanceValueLabel.setText("₹" + String.format("%.2f", account.getBalance()));
            interestLabel.setText("Annual Interest (4%): ₹"
                + String.format("%.2f", account.calculateInterest()));
        } else if (name.equals("HISTORY")) {
            historyModel.clear();
            if (account.getHistory().isEmpty()) {
                historyModel.addElement("  No transactions yet.");
            } else {
                for (Transaction t : account.getHistory()) {
                    historyModel.addElement("  " + t.toString());
                }
            }
        }
    }

    // =========================================================
    // UI BUILDER HELPERS
    // =========================================================
    private JPanel darkPanel() {
        JPanel p = new JPanel();
        p.setBackground(BG_DARK);
        p.setBorder(new EmptyBorder(20, 20, 20, 20));
        return p;
    }

    private JPanel cardPanel() {
        JPanel p = new JPanel();
        p.setBackground(BG_CARD);
        p.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 65, 85), 1),
            new EmptyBorder(20, 20, 20, 20)
        ));
        return p;
    }

    private JLabel titleLabel(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(new Font("Segoe UI", Font.BOLD, 20));
        l.setForeground(ACCENT);
        return l;
    }

    private JLabel styledLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_LABEL);
        l.setForeground(TEXT_GRAY);
        return l;
    }

    private JLabel msgLabel() {
        JLabel l = new JLabel(" ", SwingConstants.CENTER);
        l.setFont(FONT_SMALL);
        l.setForeground(RED);
        return l;
    }

    private JTextField styledTextField() {
        JTextField f = new JTextField();
        styleTextField(f);
        return f;
    }

    private void styleTextField(JTextField f) {
        f.setBackground(new Color(51, 65, 85));
        f.setForeground(TEXT_WHITE);
        f.setCaretColor(TEXT_WHITE);
        f.setFont(FONT_LABEL);
        f.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(ACCENT, 1),
            new EmptyBorder(8, 10, 8, 10)
        ));
        f.setPreferredSize(new Dimension(300, 40));
    }

    private JButton styledButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(TEXT_WHITE);
        b.setFont(FONT_BOLD);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(300, 44));
        b.setBorder(new EmptyBorder(10, 20, 10, 20));
        return b;
    }

    private JButton backButton() {
        JButton b = styledButton("← Back to Menu", BG_CARD);
        b.setBorder(BorderFactory.createLineBorder(TEXT_GRAY, 1));
        b.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        return b;
    }

    private GridBagConstraints gbc() {
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 30, 10, 30);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0;
        return g;
    }

    private double parseAmount(String text) throws InvalidAmountException {
        try {
            double val = Double.parseDouble(text.trim());
            if (val <= 0) throw new InvalidAmountException("Amount must be greater than zero.");
            return val;
        } catch (NumberFormatException e) {
            throw new InvalidAmountException("Please enter a valid number.");
        }
    }
}
