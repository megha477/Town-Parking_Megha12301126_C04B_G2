package GUI;

import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JFrame {

    public static void main(String[] args) {
        ThemeUtil.applyDarkTheme();

        EventQueue.invokeLater(() -> {
            SplashScreen s = new SplashScreen();
            s.setVisible(true);
        });
    }

    public SplashScreen() {
        setUndecorated(true);
        setSize(500, 300);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("🚗 TOWN PARKING SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        JLabel bar = new JLabel("████████████", SwingConstants.CENTER);
        bar.setFont(new Font("Consolas", Font.BOLD, 26));
        bar.setForeground(new Color(0, 200, 255));

        JLabel footer = new JLabel("Contact: megha44@gmail.com", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footer.setForeground(new Color(180,180,180));

        setLayout(new BorderLayout());
        add(title, BorderLayout.NORTH);
        add(bar, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        new Timer(2000, e -> {
            dispose();
            LoginView.main(new String[]{});
        }).start();
    }
}
