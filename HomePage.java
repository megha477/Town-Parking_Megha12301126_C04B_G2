package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Date;

import CustomerOperationsModel.Booking;
import CustomerOperationsModel.Payment;
import PEOoperationsModel.PEO;

public class HomePage extends JFrame {

    private JComboBox<String> locationList;
    private JTextField spotField, dateField, timeField, durationField, plateField, cardInput;
    private JLabel statusLabel, priceLabel;

    Booking booking = new Booking();
    Payment payment = new Payment();
    PEO peo = new PEO();

    // Shared values for PayView + ReservationView
    public static String lastSpot = "";
    public static String lastDate = "";
    public static String lastTime = "";
    public static String lastDuration = "";
    public static String lastPrice = "";
    public static String lastPlate = "";

    public HomePage() {

        setTitle("Town Parking - Dashboard");
        setSize(550, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(25, 25, 25));
        panel.setLayout(null);
        setContentPane(panel);

        // HEADER
        JLabel header = new JLabel(" TOWN PARKING", SwingConstants.CENTER);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBounds(130, 10, 300, 30);
        panel.add(header);

        // LOGOUT
        JButton logout = new JButton("Logout");
        styleButton(logout);
        logout.setBounds(400, 10, 110, 30);
        logout.addActionListener(e -> {
            new LoginView().setVisible(true);
            dispose();
        });
        panel.add(logout);

        // GREETING
        JLabel welcome = new JLabel("Welcome, " + LoginView.user);
        welcome.setForeground(Color.LIGHT_GRAY);
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        welcome.setBounds(20, 50, 400, 20);
        panel.add(welcome);

        // LOCATION DROPDOWN
        JLabel locLabel = label("Select Location:");
        locLabel.setBounds(20, 90, 150, 25);
        panel.add(locLabel);

        String[] locations = { "Chandigarh", "Jalandhar", "Una", "Kangra" };
        locationList = new JComboBox<>(locations);
        locationList.setBounds(180, 90, 200, 28);
        styleDropdown(locationList);
        panel.add(locationList);

        // SPOT NUMBER
        JLabel spotLabel = label("Parking Spot:");
        spotLabel.setBounds(20, 130, 150, 25);
        panel.add(spotLabel);

        spotField = inputField(180, 130);
        panel.add(spotField);

        JButton checkSpot = smallButton("Check");
        checkSpot.setBounds(390, 130, 90, 28);
        checkSpot.addActionListener(this::checkSpotAction);
        panel.add(checkSpot);

        // DATE PICKER
        JLabel dateLabel = label("Date:");
        dateLabel.setBounds(20, 170, 150, 25);
        panel.add(dateLabel);

        dateField = inputField(180, 170);
        panel.add(dateField);

        JButton todayBtn = smallButton("Today");
        todayBtn.setBounds(390, 170, 90, 28);
        todayBtn.addActionListener(e -> dateField.setText(new SimpleDateFormat("dd/MM/yyyy").format(new Date())));
        panel.add(todayBtn);

        // TIME
        JLabel timeLabel = label("Start Time (HH:mm):");
        timeLabel.setBounds(20, 210, 160, 25);
        panel.add(timeLabel);

        timeField = inputField(180, 210);
        panel.add(timeField);

        JButton nowBtn = smallButton("Now");
        nowBtn.setBounds(390, 210, 90, 28);
        nowBtn.addActionListener(e -> timeField.setText(new SimpleDateFormat("HH:mm").format(new Date())));
        panel.add(nowBtn);

        // DURATION
        JLabel durationLabel = label("Duration (hrs):");
        durationLabel.setBounds(20, 250, 150, 25);
        panel.add(durationLabel);

        durationField = inputField(180, 250);
        panel.add(durationField);

        JButton calcBtn = smallButton("Calc");
        calcBtn.setBounds(390, 250, 90, 28);
        calcBtn.addActionListener(this::calculatePrice);
        panel.add(calcBtn);

        // LICENSE PLATE
        JLabel plateLabel = label("License Plate:");
        plateLabel.setBounds(20, 290, 150, 25);
        panel.add(plateLabel);

        plateField = inputField(180, 290);
        panel.add(plateField);

        // CARD INPUT
        JLabel cardLabel = label("Card Number:");
        cardLabel.setBounds(20, 330, 150, 25);
        panel.add(cardLabel);

        cardInput = inputField(180, 330);
        panel.add(cardInput);

        // PRICE DISPLAY
        priceLabel = new JLabel("Price: ₹0");
        priceLabel.setForeground(new Color(255, 180, 50));
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        priceLabel.setBounds(180, 360, 200, 25);
        panel.add(priceLabel);

        // BOOK BUTTON
        JButton bookBtn = new JButton("Book Parking Spot");
        styleButton(bookBtn);
        bookBtn.setBounds(140, 400, 260, 35);
        bookBtn.addActionListener(this::bookParking);
        panel.add(bookBtn);

        // STATUS
        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setForeground(Color.GREEN);
        statusLabel.setBounds(50, 440, 420, 25);
        panel.add(statusLabel);
    }

    // UI Helpers
    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(Color.WHITE);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return l;
    }

    private JTextField inputField(int x, int y) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, 200, 28);
        tf.setBackground(new Color(45, 45, 45));
        tf.setForeground(Color.WHITE);
        return tf;
    }

    private JButton smallButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(70, 70, 70));
        btn.setForeground(Color.WHITE);
        return btn;
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(70, 130, 255));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    private void styleDropdown(JComboBox box) {
        box.setBackground(new Color(45, 45, 45));
        box.setForeground(Color.WHITE);
    }

    // Logic
    private void checkSpotAction(ActionEvent e) {
        if (!booking.checkParkingSpace(spotField.getText()) && !peo.checkParkingSpace(spotField.getText())) {
            statusLabel.setText("✔ Spot Available");
            statusLabel.setForeground(Color.GREEN);
        } else {
            statusLabel.setText(" Spot Occupied");
            statusLabel.setForeground(Color.RED);
        }
    }

    private void calculatePrice(ActionEvent e) {
        if (durationField.getText().isEmpty())
            return;
        double p = payment.price(Double.parseDouble(durationField.getText()));
        priceLabel.setText("Price: Rs" + p);
    }

    private void bookParking(ActionEvent e) {
        try {
            lastSpot = spotField.getText();
            lastDate = dateField.getText();
            lastTime = timeField.getText();
            lastDuration = durationField.getText();
            lastPrice = priceLabel.getText().replace("Price: Rs", "");
            lastPlate = plateField.getText();

            booking.bookparkingSpace(
                    LoginView.user,
                    booking.bookingID(),
                    lastDate,
                    lastTime,
                    lastDuration,
                    lastSpot,
                    lastPrice,
                    "Paid",
                    lastPlate);

            statusLabel.setText("✔ Parking Booked Successfully!");
            statusLabel.setForeground(Color.GREEN);

        } catch (Exception ex) {
            statusLabel.setText("⚠ Error: Check entered details");
            statusLabel.setForeground(Color.RED);
        }
    }

    public static void main(String[] args) {
        new HomePage().setVisible(true);
    }
}
