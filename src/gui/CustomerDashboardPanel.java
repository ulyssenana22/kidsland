package gui;

import dao.CustomerHistoryDAO;
import model.Customer;
import model.CustomerTransaction;
import util.MoneyUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CustomerDashboardPanel extends JPanel {
    private final MainFrame frame;
    private final CustomerHistoryDAO historyDAO = new CustomerHistoryDAO();
    private final JLabel titleLabel = new JLabel("", JLabel.CENTER);
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"Booking ref", "Date", "Rides", "Total", "Status"}, 0
    );

    public CustomerDashboardPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(16, 16));
        setBackground(Theme.LIGHT);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        titleLabel.setFont(Theme.TITLE);
        titleLabel.setForeground(Theme.BLUE);
        add(titleLabel, BorderLayout.NORTH);

        JTable table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(Theme.LIGHT);

        JButton browseButton = new JButton("Browse and book rides");
        JButton refreshButton = new JButton("Refresh history");
        JButton logoutButton = new JButton("Logout");

        bottom.add(refreshButton);
        bottom.add(browseButton);
        bottom.add(logoutButton);
        add(bottom, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> refresh());
        browseButton.addActionListener(e -> frame.showRideBrowser());
        logoutButton.addActionListener(e -> frame.showWelcome());
    }

    public void refresh() {
        tableModel.setRowCount(0);

        Customer customer = frame.getSession().getCustomer();
        if (customer == null) {
            titleLabel.setText("Customer Dashboard");
            return;
        }

        titleLabel.setText("My Bookings - " + customer.getName());

        try {
            List<CustomerTransaction> transactions = historyDAO.findTransactionsByCustomerId(customer.getCustomerId());

            for (CustomerTransaction transaction : transactions) {
                tableModel.addRow(new Object[]{
                        transaction.getReference(),
                        transaction.getBookingDate(),
                        transaction.getRidesSummary(),
                        MoneyUtils.format(transaction.getTotalAmount()),
                        transaction.getPaymentStatus()
                });
            }

            if (transactions.isEmpty()) {
                tableModel.addRow(new Object[]{"No bookings yet", "", "", "", ""});
            }

        } catch (Exception e) {
            tableModel.addRow(new Object[]{"Database error", e.getMessage(), "", "", ""});
        }
    }
}
