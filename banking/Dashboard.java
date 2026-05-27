package banking;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    JTextArea area;

    public Dashboard() {

        setTitle("Walya Bank Dashboard");

        setSize(700, 500);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        area = new JTextArea();

        add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel panel = new JPanel(new GridLayout(1, 5));

        JButton open = new JButton("Open Account");

        JButton deposit = new JButton("Deposit");

        JButton withdraw = new JButton("Withdraw");

        JButton transfer = new JButton("Transfer");

        JButton about = new JButton("About Me");

        open.addActionListener(e -> openAccount());

        deposit.addActionListener(e -> depositMoney());

        withdraw.addActionListener(e -> withdrawMoney());

        transfer.addActionListener(e -> transferMoney());

        about.addActionListener(e -> aboutMe());

        panel.add(open);

        panel.add(deposit);

        panel.add(withdraw);

        panel.add(transfer);

        panel.add(about);

        add(panel, BorderLayout.SOUTH);
    }

    private void openAccount() {

        try {

            String accountNo =
                    JOptionPane.showInputDialog(
                            "Enter Account Number");

            String customer =
                    JOptionPane.showInputDialog(
                            "Enter Customer Name");

            double balance = Double.parseDouble(
                    JOptionPane.showInputDialog(
                            "Enter Initial Balance"));

            String[] options = {
                    "Savings",
                    "Checking",
                    "Fixed Deposit",
                    "Student"
            };

            int choice = JOptionPane.showOptionDialog(
                    this,
                    "Select Account Type",
                    "Walya Bank",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            String type = options[choice];

            BankDatabase.createAccount(
                    accountNo,
                    customer,
                    type,
                    balance
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Account Created Successfully");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }

    private void depositMoney() {

        try {

            String acc =
                    JOptionPane.showInputDialog(
                            "Enter Account Number");

            double amount = Double.parseDouble(
                    JOptionPane.showInputDialog(
                            "Enter Amount"));

            double balance =
                    BankDatabase.deposit(acc, amount);

            JOptionPane.showMessageDialog(
                    this,
                    "Added Successfully\nYour Balance Is: "
                            + balance);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }

    private void withdrawMoney() {

        try {

            String acc =
                    JOptionPane.showInputDialog(
                            "Enter Account Number");

            double amount = Double.parseDouble(
                    JOptionPane.showInputDialog(
                            "Enter Amount"));

            double balance =
                    BankDatabase.withdraw(acc, amount);

            JOptionPane.showMessageDialog(
                    this,
                    "Withdraw Successful\nYour Balance Is: "
                            + balance);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }

    private void transferMoney() {

        try {

            String sender =
                    JOptionPane.showInputDialog(
                            "Enter Your Account Number");

            String receiver =
                    JOptionPane.showInputDialog(
                            "Enter Receiver Account Number");

            double amount = Double.parseDouble(
                    JOptionPane.showInputDialog(
                            "Enter Transfer Amount"));

            BankDatabase.transfer(
                    sender,
                    receiver,
                    amount);

            JOptionPane.showMessageDialog(
                    this,
                    "Transfer Successful");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }

    private void aboutMe() {

        String acc =
                JOptionPane.showInputDialog(
                        "Enter Account Number");

        String details =
                BankDatabase.getAccountDetails(acc);

        area.setText(details);
    }
}