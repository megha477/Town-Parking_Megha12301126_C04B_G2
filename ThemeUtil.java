package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ThemeUtil {

    // Call this once at app start (in SplashScreen)
    public static void applyDarkTheme() {
        UIManager.put("Panel.background", new Color(20, 20, 20));
        UIManager.put("OptionPane.background", new Color(20, 20, 20));
        UIManager.put("OptionPane.messageForeground", Color.WHITE);
        UIManager.put("Label.foreground", Color.WHITE);
        UIManager.put("Button.background", new Color(45, 45, 45));
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("TextField.background", new Color(35, 35, 35));
        UIManager.put("TextField.foreground", Color.WHITE);
        UIManager.put("PasswordField.background", new Color(35, 35, 35));
        UIManager.put("PasswordField.foreground", Color.WHITE);
    }

    // Rounded button with hover
    public static JButton createRoundedButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                    RenderingHints.VALUE_ANTIALIAS_ON);

                Color base = new Color(60, 60, 60);
                Color hover = new Color(90, 90, 90);
                Color press = new Color(40, 40, 40);

                ButtonModel model = getModel();
                if (model.isPressed()) {
                    g2.setColor(press);
                } else if (model.isRollover()) {
                    g2.setColor(hover);
                } else {
                    g2.setColor(base);
                }

                Shape round = new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 20, 20);
                g2.fill(round);

                g2.setColor(Color.WHITE);
                Font f = getFont().deriveFont(Font.BOLD);
                g2.setFont(f);

                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }

            @Override
            public void updateUI() {
                // stop default LAF changing our style
            }
        };

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return button;
    }
}
