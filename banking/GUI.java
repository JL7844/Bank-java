package banking;

import javax.swing.*;
import java.awt.*;

public class GUI extends JFrame {
    private Bank bank;

    public GUI(Bank bank) {
        this.bank = bank;
        setTitle("Banking System");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initializeUI();
    }

    private void initializeUI() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Welcome to " + bank.getName(), SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 24));
        panel.add(title);

        JButton addCustomerBtn = new JButton("Add Customer");
        JButton openAccountBtn = new JButton("Open Account");
        JButton depositBtn = new JButton("Deposit Money");
        JButton showDetailsBtn = new JButton("Show Account Details");
        JButton saveBtn = new JButton("Save Data");

        panel.add(addCustomerBtn);
        panel.add(openAccountBtn);
        panel.add(depositBtn);
        panel.add(showDetailsBtn);
        panel.add(saveBtn);

        add(panel, BorderLayout.CENTER);

        addCustomerBtn.addActionListener(e -> addCustomerAction());
        openAccountBtn.addActionListener(e -> openAccountAction());
        depositBtn.addActionListener(e -> depositAction());
        showDetailsBtn.addActionListener(e -> showDetailsAction());
        saveBtn.addActionListener(e -> {
            try {
                FileHandler.saveBankState(bank, "bank_data.dat");
                JOptionPane.showMessageDialog(this, "Data saved successfully.");
            } catch (BankingException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void addCustomerAction() {
        String id = JOptionPane.showInputDialog(this, "Enter Customer ID:");
        if (id == null || id.isEmpty()) return;
        String name = JOptionPane.showInputDialog(this, "Enter Name:");
        String phone = JOptionPane.showInputDialog(this, "Enter Phone:");
        
        Customer c = new Customer(id, name, "N/A", phone, "N/A");
        try {
            bank.addCustomer(c);
            JOptionPane.showMessageDialog(this, "Customer added successfully.");
        } catch (BankingException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openAccountAction() {
        String custId = JOptionPane.showInputDialog(this, "Enter Customer ID:");
        if (custId == null) return;
        
        Customer c = bank.searchCustomer(custId);
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Customer not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String[] types = {"Savings", "Current", "Fixed Deposit"};
        int choice = JOptionPane.showOptionDialog(this, "Select Account Type", "Account Type",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, types, types[0]);

        String accNum = JOptionPane.showInputDialog(this, "Enter new Account Number:");
        String initBalStr = JOptionPane.showInputDialog(this, "Enter Initial Balance:");
        try {
            double bal = Double.parseDouble(initBalStr);
            Account acc;
            if (choice == 0) {
                acc = new SavingsAccount(accNum, bal, custId);
            } else if (choice == 1) {
                acc = new CurrentAccount(accNum, bal, custId);
            } else {
                acc = new FixedDepositAccount(accNum, bal, custId, 12);
            }
            bank.addAccount(custId, acc);
            JOptionPane.showMessageDialog(this, "Account opened successfully.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void depositAction() {
        String accNum = JOptionPane.showInputDialog(this, "Enter Account Number:");
        Account acc = bank.searchAccount(accNum);
        if (acc == null) {
            JOptionPane.showMessageDialog(this, "Account not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String amtStr = JOptionPane.showInputDialog(this, "Enter Amount to Deposit:");
        try {
            double amt = Double.parseDouble(amtStr);
            acc.deposit(amt);
            JOptionPane.showMessageDialog(this, "Deposit successful. New Balance: " + acc.getBalance());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showDetailsAction() {
        String accNum = JOptionPane.showInputDialog(this, "Enter Account Number:");
        Account acc = bank.searchAccount(accNum);
        if (acc == null) {
            JOptionPane.showMessageDialog(this, "Account not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        StringBuilder details = new StringBuilder();
        details.append("Account Number: ").append(acc.getAccountNumber()).append("\n");
        details.append("Customer ID: ").append(acc.getCustomerId()).append("\n");
        details.append("Type: ").append(acc.getClass().getSimpleName()).append("\n");
        details.append("Balance: $").append(acc.getBalance()).append("\n");
        details.append("\nTransactions:\n");
        for (String t : acc.getTransactions()) {
            details.append(t).append("\n");
        }

        JTextArea textArea = new JTextArea(details.toString());
        textArea.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Account Details", JOptionPane.INFORMATION_MESSAGE);
    }
}
