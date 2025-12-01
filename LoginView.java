package GUI;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LoginView extends JFrame {

    public static String user; // Stores logged-in user globally

    private JPanel contentPane;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                LoginView frame = new LoginView();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public LoginView() {
        setTitle("Town Parking - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 350);
        setLocationRelativeTo(null);

        try {
            ImageIcon icon = new ImageIcon("assets/car_icon.png");
            setIconImage(icon.getImage());
        } catch (Exception ignored) {}

        contentPane = new JPanel(new BorderLayout());
        contentPane.setBackground(new Color(20, 20, 20));
        setContentPane(contentPane);

        // HEADER
        JLabel header = new JLabel(" TOWN PARKING", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setForeground(Color.WHITE);
        contentPane.add(header, BorderLayout.NORTH);

        // CENTER PANEL
        JPanel center = new JPanel();
        center.setBackground(new Color(20, 20, 20));
        center.setLayout(null);
        contentPane.add(center, BorderLayout.CENTER);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setForeground(Color.WHITE);
        userLabel.setBounds(80, 60, 100, 25);
        center.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(180, 60, 200, 25);
        center.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(Color.WHITE);
        passLabel.setBounds(80, 100, 100, 25);
        center.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(180, 100, 200, 25);
        center.add(passwordField);

        // BUTTONS
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(180, 150, 90, 32);
        loginBtn.setBackground(new Color(46, 204, 113));
        loginBtn.setForeground(Color.BLACK);
        loginBtn.setFocusable(false);
        loginBtn.addActionListener(e -> {
            playClick();

            user = usernameField.getText().trim();

            if (user.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter username.");
                return;
            }

            HomePage page = new HomePage();
            page.setVisible(true);
            dispose();
        });
        center.add(loginBtn);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(290, 150, 90, 32);
        registerBtn.setBackground(new Color(52, 152, 219));
        registerBtn.setForeground(Color.BLACK);
        registerBtn.setFocusable(false);
        registerBtn.addActionListener(e -> {
            playClick();
            RegistrationView reg = new RegistrationView();
            reg.setVisible(true);
        });
        center.add(registerBtn);

        // FOOTER
        JLabel footer = new JLabel("Contact: meghadhiman078@gmail.com", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footer.setForeground(new Color(170, 170, 170));
        contentPane.add(footer, BorderLayout.SOUTH);
    }

    private void playClick() {
        Toolkit.getDefaultToolkit().beep();
    }
}
