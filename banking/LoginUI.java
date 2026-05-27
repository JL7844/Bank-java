package banking;

import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {

    JTextField nameField;
    JPasswordField pinField;

    public LoginUI() {

        setTitle("Walya Bank");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(8, 1));

        JLabel title = new JLabel("Walya Bank", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel slogan =
                new JLabel("The bank along with your growth",
                        SwingConstants.CENTER);

        nameField = new JTextField();
        pinField = new JPasswordField();

        JButton signIn = new JButton("Sign In");

        JButton signUp =
                new JButton("I don't have an account - Sign Up");

        signIn.addActionListener(e -> login());

        signUp.addActionListener(e -> {
            new SignUpUI().setVisible(true);
            dispose();
        });

        panel.add(title);
        panel.add(slogan);
        panel.add(new JLabel("Enter Name"));
        panel.add(nameField);
        panel.add(new JLabel("Enter Pin"));
        panel.add(pinField);
        panel.add(signIn);
        panel.add(signUp);

        add(panel);
    }

    private void login() {

        String name = nameField.getText();

        String pin = new String(pinField.getPassword());

        boolean success = BankDatabase.signIn(name, pin);

        if (success) {

            Dashboard dashboard = new Dashboard();
            dashboard.setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Invalid Name or Pin");
        }
    }
}