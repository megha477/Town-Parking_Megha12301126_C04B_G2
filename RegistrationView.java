package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;

import RegistrationLoginModel.Register;

public class RegistrationView extends JFrame {

    private JTextField nameInput, emailInput, addressInput, phoneInput, userText;
    private JPasswordField passwordText;
    private JLabel success;

    public RegistrationView() {
        setTitle("Town Parking - Register");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 460);
        setLocationRelativeTo(null);

        // Dark theme background
        JPanel contentPane = new JPanel();
        contentPane.setBackground(new Color(25, 25, 25));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // HEADER
        JLabel header = new JLabel(" TOWN PARKING - Register", SwingConstants.CENTER);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.setBounds(30, 10, 400, 40);
        contentPane.add(header);

        // Form Labels + Inputs
        int y = 70;

        contentPane.add(createLabel("Full Name:", 40, y));
        nameInput = createInput(180, y);
        contentPane.add(nameInput);

        y += 35;
        contentPane.add(createLabel("Email:", 40, y));
        emailInput = createInput(180, y);
        contentPane.add(emailInput);

        y += 35;
        contentPane.add(createLabel("Phone:", 40, y));
        phoneInput = createInput(180, y);
        contentPane.add(phoneInput);

        y += 35;
        contentPane.add(createLabel("Address:", 40, y));
        addressInput = createInput(180, y);
        contentPane.add(addressInput);

        y += 35;
        contentPane.add(createLabel("Username:", 40, y));
        userText = createInput(180, y);
        contentPane.add(userText);

        y += 35;
        contentPane.add(createLabel("Password:", 40, y));
        passwordText = new JPasswordField();
        passwordText.setBounds(180, y, 200, 28);
        passwordText.setBackground(new Color(45, 45, 45));
        passwordText.setForeground(Color.WHITE);
        contentPane.add(passwordText);

        // REGISTER BUTTON
        JButton registerButton = new JButton("Create Account");
        registerButton.setBounds(140, 300, 180, 35);
        styleButton(registerButton);
        registerButton.addActionListener(this::registerAction);
        contentPane.add(registerButton);

        // LOGIN LINK
        JButton loginButton = new JButton("Already have an account? Login");
        loginButton.setBounds(110, 345, 240, 30);
        loginButton.setForeground(new Color(150, 150, 255));
        loginButton.setBackground(null);
        loginButton.setBorder(null);
        loginButton.addActionListener(e -> {
            new LoginView().setVisible(true);
            dispose();
        });
        contentPane.add(loginButton);

        // FOOTER
        JLabel footer = new JLabel("Contact: meghadhiman078@gmail.com", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footer.setForeground(Color.GRAY);
        footer.setBounds(100, 390, 260, 20);
        contentPane.add(footer);

        // SUCCESS TEXT
        success = new JLabel("", SwingConstants.CENTER);
        success.setBounds(80, 260, 300, 30);
        success.setForeground(Color.GREEN);
        contentPane.add(success);
    }

    // Utility for label
    private JLabel createLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 120, 25);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return label;
    }

    // Utility for input field
    private JTextField createInput(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 200, 28);
        field.setBackground(new Color(45, 45, 45));
        field.setForeground(Color.WHITE);
        return field;
    }

    // Style button method
    private void styleButton(JButton btn) {
        btn.setBackground(new Color(70, 130, 255));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    // Registration process
    private void registerAction(ActionEvent e) {
        try {
            if (nameInput.getText().isEmpty() || emailInput.getText().isEmpty() ||
                    phoneInput.getText().isEmpty() || addressInput.getText().isEmpty() ||
                    userText.getText().isEmpty() || String.valueOf(passwordText.getPassword()).isEmpty()) {

                success.setForeground(Color.RED);
                success.setText("⚠ Please fill all fields.");
                return;
            }

            Register rg = new Register();
            rg.writeUser(
                    nameInput.getText(), "customer", emailInput.getText(), userText.getText(),
                    phoneInput.getText(), addressInput.getText(),
                    String.valueOf(passwordText.getPassword()));

            success.setForeground(Color.GREEN);
            success.setText("✔ Registered Successfully!");

        } catch (IOException ex) {
            success.setForeground(Color.RED);
            success.setText("Error saving data!");
        }
    }

    public static void main(String[] args) {
        new RegistrationView().setVisible(true);
    }
}
