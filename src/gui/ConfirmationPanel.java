package gui;

import model.BookingResult;
import util.MoneyUtils;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

public class ConfirmationPanel extends JPanel {
    private final MainFrame frame;
    private final JLabel referenceLabel = new JLabel("", JLabel.CENTER);
    private final JLabel amountLabel = new JLabel("", JLabel.CENTER);
    private final JLabel statusLabel = new JLabel("", JLabel.CENTER);

    public ConfirmationPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(20, 20));
        setBackground(Theme.LIGHT);
        setBorder(BorderFactory.createEmptyBorder(60, 120, 60, 120));

        JLabel title = new JLabel("Payment Successful", JLabel.CENTER);
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.BLUE);
        add(title, BorderLayout.NORTH);

        JPanel details = new JPanel(new GridLayout(3, 1, 12, 12));
        details.setBackground(Theme.CARD);
        details.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        details.add(referenceLabel);
        details.add(amountLabel);
        details.add(statusLabel);

        add(details, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(Theme.LIGHT);

        JButton historyButton = new JButton("View my transactions");
        JButton homeButton = new JButton("Back to home");

        bottom.add(historyButton);
        bottom.add(homeButton);
        add(bottom, BorderLayout.SOUTH);

        historyButton.addActionListener(e -> {
            if (frame.getSession().getCustomer() != null) {
                frame.showCustomerDashboard();
            } else {
                frame.showWelcome();
            }
        });
        homeButton.addActionListener(e -> frame.showWelcome());
    }

    public void setBookingResult(BookingResult result) {
        referenceLabel.setText("Booking reference: " + result.getReference());
        amountLabel.setText("Amount paid: " + MoneyUtils.format(result.getAmount()));
        statusLabel.setText("Status: " + result.getStatus());
    }
}
