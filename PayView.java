package GUI;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PayView extends JFrame {

	private JPanel contentPane;
	private JLabel priceLabel;
	private JTextField creditCardInput;
	private JLabel messageLabel;

	public PayView() {
		setTitle("Payment Page");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 550, 400);

		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		// Header
		JLabel header = new JLabel("PAYMENT", SwingConstants.CENTER);
		header.setFont(new Font("Segoe UI", Font.BOLD, 18));
		header.setBounds(150, 15, 200, 30);
		contentPane.add(header);

		// PRICE LABEL
		JLabel priceText = new JLabel("Amount Payable:", SwingConstants.LEFT);
		priceText.setBounds(40, 80, 200, 25);
		contentPane.add(priceText);

		// 🔥 show stored price from HomePage
		priceLabel = new JLabel("₹" + HomePage.lastPrice, SwingConstants.LEFT);
		priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
		priceLabel.setBounds(180, 80, 200, 25);
		contentPane.add(priceLabel);

		// Credit Card Label
		JLabel lblCard = new JLabel("Enter Card Number:");
		lblCard.setBounds(40, 130, 200, 25);
		contentPane.add(lblCard);

		creditCardInput = new JTextField();
		creditCardInput.setBounds(180, 130, 200, 25);
		contentPane.add(creditCardInput);

		// Payment Method Dropdown
		JLabel methodLabel = new JLabel("Payment Method:");
		methodLabel.setBounds(40, 170, 200, 25);
		contentPane.add(methodLabel);

		JComboBox<String> paymentMethods = new JComboBox<>(new String[] { "Credit Card", "Debit Card", "PayPal" });
		paymentMethods.setBounds(180, 170, 200, 25);
		contentPane.add(paymentMethods);

		// Pay Button
		JButton payButton = new JButton("Pay Now");
		payButton.setBackground(new Color(0, 150, 0));
		payButton.setForeground(Color.WHITE);
		payButton.setBounds(150, 220, 200, 35);
		contentPane.add(payButton);

		// Message Label
		messageLabel = new JLabel("", SwingConstants.CENTER);
		messageLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
		messageLabel.setBounds(40, 270, 450, 30);
		contentPane.add(messageLabel);

		// Back Button
		JButton backButton = new JButton("Back");
		backButton.setBounds(420, 15, 80, 25);
		contentPane.add(backButton);

		backButton.addActionListener(e -> {
			new HomePage().setVisible(true);
			dispose();
		});

		// PAY BUTTON ACTION
		payButton.addActionListener(e -> processPayment());
	}

	private void processPayment() {
		String card = creditCardInput.getText();

		if (card.length() < 8) {
			messageLabel.setForeground(Color.RED);
			messageLabel.setText("⚠ Invalid Card Number!");
			return;
		}

		messageLabel.setForeground(Color.GREEN);
		messageLabel.setText("✔ Payment Successful!");

		// After success → open Reservation page
		new ReservationView().setVisible(true);
		dispose();
	}

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				PayView pv = new PayView();
				pv.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}
}
