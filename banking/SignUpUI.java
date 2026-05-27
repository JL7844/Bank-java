package banking;

import javax.swing.*;
import java.awt.*;

public class SignUpUI extends JFrame {

    JTextField nameField;
    JPasswordField pinField;
    JPasswordField confirmField;

    public SignUpUI() {

        setTitle("Walya Bank Sign Up");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(10, 1));

        JLabel title = new JLabel("Walya Bank", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel slogan =
                new JLabel("The bank along with your growth",
                        SwingConstants.CENTER);

        nameField = new JTextField();

        pinField = new JPasswordField();

        confirmField = new JPasswordField();

        JButton signUp = new JButton("Create Account");

        JButton login =
                new JButton("Already Have an Account? Sign In");

        signUp.addActionListener(e -> register());

        login.addActionListener(e -> {

            new LoginUI().setVisible(true);

            dispose();
        });

        panel.add(title);
        panel.add(slogan);

        panel.add(new JLabel("Enter Name"));
        panel.add(nameField);

        panel.add(new JLabel("New Pin"));
        panel.add(pinField);

        panel.add(new JLabel("Confirm Pin"));
        panel.add(confirmField);

        panel.add(signUp);
        panel.add(login);

        add(panel);
    }

    private void register() {

        String name = nameField.getText();

        String pin = new String(pinField.getPassword());

        String confirm = new String(confirmField.getPassword());

        if (!pin.equals(confirm)) {

            JOptionPane.showMessageDialog(this,
                    "Pins do not match");

            return;
        }

        boolean success = BankDatabase.signUp(name, pin);

        if (success) {

            JOptionPane.showMessageDialog(this,
                    "Account Created Successfully");

            new LoginUI().setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(this,
                    "User Already Exists");
        }
    }
}