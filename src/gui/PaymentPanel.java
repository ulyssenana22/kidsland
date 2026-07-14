package gui;

import model.BookingResult;
import service.CheckoutService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class PaymentPanel extends JPanel {
    private final MainFrame frame;
    private final CheckoutService checkoutService = new CheckoutService();

    private final JTextField guestNameField = new JTextField(24);
    private final JTextField guestEmailField = new JTextField(24);
    private final JTextField guestPhoneField = new JTextField(24);
    private final JComboBox<String> methodCombo = new JComboBox<>(new String[]{"credit_card", "debit_card", "paypal"});
    private final JProgressBar progressBar = new JProgressBar(0, 100);

    public PaymentPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new GridBagLayout());
        setBackground(Theme.LIGHT);
        progressBar.setStringPainted(true);
    }

    public void refresh() {
        removeAll();

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Theme.CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(25, 40, 25, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 9, 9, 9);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Secure Payment", JLabel.CENTER);
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.BLUE);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);
        gbc.gridwidth = 1;

        if (frame.getSession().isGuest()) {
            gbc.gridy++;
            gbc.gridx = 0;
            card.add(new JLabel("Guest name:"), gbc);
            gbc.gridx = 1;
            card.add(guestNameField, gbc);

            gbc.gridy++;
            gbc.gridx = 0;
            card.add(new JLabel("Guest email:"), gbc);
            gbc.gridx = 1;
            card.add(guestEmailField, gbc);

            gbc.gridy++;
            gbc.gridx = 0;
            card.add(new JLabel("Guest phone:"), gbc);
            gbc.gridx = 1;
            card.add(guestPhoneField, gbc);
        }

        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Payment method:"), gbc);
        gbc.gridx = 1;
        card.add(methodCombo, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Card number:"), gbc);
        gbc.gridx = 1;
        card.add(new JTextField("4111 1111 1111 1111", 24), gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Processing:"), gbc);
        gbc.gridx = 1;
        progressBar.setValue(0);
        card.add(progressBar, gbc);

        JButton backButton = new JButton("Back to cart");
        JButton confirmButton = new JButton("Confirm payment");

        gbc.gridy++;
        gbc.gridx = 0;
        card.add(backButton, gbc);
        gbc.gridx = 1;
        card.add(confirmButton, gbc);

        add(card);

        backButton.addActionListener(e -> frame.showCart());
        confirmButton.addActionListener(e -> processPayment());

        revalidate();
        repaint();
    }

    private void processPayment() {
        if (frame.getCart().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty.");
            return;
        }

        if (frame.getSession().isGuest()) {
            if (guestNameField.getText().trim().isBlank() || guestEmailField.getText().trim().isBlank()) {
                JOptionPane.showMessageDialog(this, "Guest name and email are required.");
                return;
            }
        }

        progressBar.setValue(0);

        javax.swing.Timer timer = new javax.swing.Timer(25, null);
        timer.addActionListener(e -> {
            int value = progressBar.getValue() + 5;
            progressBar.setValue(value);

            if (value >= 100) {
                timer.stop();

                try {
                    BookingResult result = checkoutService.checkout(
                            frame.getSession(),
                            frame.getCart(),
                            guestNameField.getText().trim(),
                            guestEmailField.getText().trim(),
                            guestPhoneField.getText().trim(),
                            (String) methodCombo.getSelectedItem()
                    );

                    frame.clearCart();
                    frame.showConfirmation(result);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Payment failed: " + ex.getMessage());
                }
            }
        });

        timer.start();
    }
}
