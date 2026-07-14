package gui;

import model.CartItem;
import model.RideOption;
import service.RideService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.util.List;

public class RideBrowserPanel extends JPanel {
    private final MainFrame frame;
    private final RideService rideService = new RideService();

    private final JComboBox<String> typeCombo = new JComboBox<>();
    private final JTextField dateField = new JTextField("2026-07-02", 10);
    private final JTextField heightField = new JTextField("", 6);
    private final JPanel cardsPanel = new JPanel();

    public RideBrowserPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(12, 12));
        setBackground(Theme.LIGHT);
        setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.setBackground(Theme.LIGHT);

        JLabel title = new JLabel("Available Rides");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.BLUE);
        top.add(title, BorderLayout.NORTH);

        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        filters.setBackground(Theme.CARD);
        filters.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));

        JButton searchButton = new JButton("Search");
        JButton cartButton = new JButton("View Cart");
        JButton homeButton = new JButton("Home");

        filters.add(new JLabel("Ride type:"));
        filters.add(typeCombo);
        filters.add(new JLabel("Date:"));
        filters.add(dateField);
        filters.add(new JLabel("Customer height cm:"));
        filters.add(heightField);
        filters.add(searchButton);
        filters.add(cartButton);
        filters.add(homeButton);

        top.add(filters, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        cardsPanel.setLayout(new GridLayout(0, 3, 16, 16));
        cardsPanel.setBackground(Theme.LIGHT);
        add(new JScrollPane(cardsPanel), BorderLayout.CENTER);

        searchButton.addActionListener(e -> refreshRides());
        cartButton.addActionListener(e -> frame.showCart());
        homeButton.addActionListener(e -> frame.showWelcome());
    }

    public void refresh() {
        typeCombo.removeAllItems();
        typeCombo.addItem("All");

        try {
            for (String type : rideService.getRideTypes()) {
                typeCombo.addItem(type);
            }
        } catch (Exception ignored) {
        }

        refreshRides();
    }

    private void refreshRides() {
        cardsPanel.removeAll();

        try {
            String type = (String) typeCombo.getSelectedItem();
            LocalDate date = LocalDate.parse(dateField.getText().trim());

            Integer height = null;
            if (!heightField.getText().trim().isBlank()) {
                height = Integer.parseInt(heightField.getText().trim());
            }

            List<RideOption> rides = rideService.searchRides(type, date, height);

            if (rides.isEmpty()) {
                cardsPanel.add(new JLabel("No rides found for these criteria."));
            } else {
                for (RideOption option : rides) {
                    cardsPanel.add(new RideCardPanel(option, selected -> {
                        String qtyText = JOptionPane.showInputDialog(this, "Quantity:", "1");
                        if (qtyText == null) return;

                        int qty = Integer.parseInt(qtyText);

                        if (qty <= 0) {
                            JOptionPane.showMessageDialog(this, "Quantity must be positive.");
                            return;
                        }

                        if (qty > selected.getAvailableSpots()) {
                            JOptionPane.showMessageDialog(this, "Not enough spots available.");
                            return;
                        }

                        frame.getCart().add(new CartItem(selected, qty));
                        JOptionPane.showMessageDialog(this, selected.getRide().getName() + " added to cart.");
                    }));
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Search error: " + ex.getMessage());
        }

        cardsPanel.revalidate();
        cardsPanel.repaint();
    }
}
