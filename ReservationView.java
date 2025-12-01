package GUI;

import javax.swing.*;
import java.awt.*;
import CustomerOperationsModel.Cancelbooking;
import CustomerOperationsModel.ViewBooking;

public class ReservationView extends JFrame {

	private JTextField spotInput;
	private JLabel statusLabel;
	private JList bookingsList;
	ViewBooking vb = new ViewBooking();

	public ReservationView() {

		setTitle("My Reservations");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 550, 400);

		JPanel contentPane = new JPanel();
		contentPane.setBackground(new Color(25, 25, 25));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel heading = new JLabel("📄 Your Bookings", SwingConstants.CENTER);
		heading.setForeground(Color.WHITE);
		heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
		heading.setBounds(130, 10, 250, 30);
		contentPane.add(heading);

		JButton btnBack = new JButton("⬅ Back");
		btnBack.setBounds(420, 10, 90, 25);
		btnBack.addActionListener(e -> {
			new HomePage().setVisible(true);
			dispose();
		});
		contentPane.add(btnBack);

		bookingsList = new JList(vb.viewBooking(LoginView.user).toArray());
		bookingsList.setBackground(new Color(45, 45, 45));
		bookingsList.setForeground(Color.WHITE);

		JScrollPane scrollPane = new JScrollPane(bookingsList);
		scrollPane.setBounds(20, 60, 500, 150);
		contentPane.add(scrollPane);

		JLabel lblSpot = new JLabel("Enter Spot to Cancel:");
		lblSpot.setForeground(Color.WHITE);
		lblSpot.setBounds(20, 230, 200, 25);
		contentPane.add(lblSpot);

		spotInput = new JTextField();
		spotInput.setBounds(200, 230, 150, 25);
		contentPane.add(spotInput);

		JButton cancelBtn = new JButton("Cancel Booking");
		cancelBtn.setBounds(170, 270, 200, 30);
		contentPane.add(cancelBtn);

		statusLabel = new JLabel("", SwingConstants.CENTER);
		statusLabel.setForeground(Color.GREEN);
		statusLabel.setBounds(50, 320, 400, 30);
		contentPane.add(statusLabel);

		cancelBtn.addActionListener(e -> cancelBooking());
	}

	private void cancelBooking() {
		String spot = spotInput.getText();

		if (spot.isEmpty()) {
			statusLabel.setForeground(Color.RED);
			statusLabel.setText("⚠ Enter a spot number");
			return;
		}

		Cancelbooking cb = new Cancelbooking();
		cb.cancelBooking(
				LoginView.user,
				HomePage.lastSpot,
				HomePage.lastDate,
				HomePage.lastTime,
				HomePage.lastDuration,
				spot,
				HomePage.lastPrice,
				"Paid",
				HomePage.lastPlate);

		bookingsList.setListData(vb.viewBooking(LoginView.user).toArray());

		statusLabel.setForeground(Color.GREEN);
		statusLabel.setText("✔ Booking Cancelled Successfully!");
	}

	public static void main(String[] args) {
		new ReservationView().setVisible(true);
	}
}
