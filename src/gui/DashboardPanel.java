package gui;

import dao.ReportDAO;
import model.Employee;
import util.MoneyUtils;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.util.Map;

public class DashboardPanel extends JPanel {
    private final MainFrame frame;
    private final ReportDAO reportDAO = new ReportDAO();

    private final JLabel titleLabel = new JLabel("", JLabel.CENTER);
    private final JLabel activeRidesLabel = createStatLabel();
    private final JLabel bookingsLabel = createStatLabel();
    private final JLabel customersLabel = createStatLabel();
    private final JLabel pendingLabel = createStatLabel();
    private final JLabel revenueLabel = createStatLabel();

    private final DefaultTableModel popularModel = new DefaultTableModel(new Object[]{"Ride", "Tickets sold"}, 0);
    private final DefaultTableModel revenueModel = new DefaultTableModel(new Object[]{"Payment day", "Revenue"}, 0);
    private final DefaultTableModel customerModel = new DefaultTableModel(new Object[]{"Customer", "Total spent"}, 0);

    public DashboardPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(18, 18));
        setBackground(Theme.LIGHT);
        setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));

        titleLabel.setFont(Theme.TITLE);
        titleLabel.setForeground(Theme.BLUE);
        add(titleLabel, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setBackground(Theme.LIGHT);

        JPanel stats = new JPanel(new GridLayout(1, 5, 12, 12));
        stats.setBackground(Theme.LIGHT);
        stats.add(activeRidesLabel);
        stats.add(bookingsLabel);
        stats.add(customersLabel);
        stats.add(pendingLabel);
        stats.add(revenueLabel);

        center.add(stats, BorderLayout.NORTH);

        JPanel tables = new JPanel(new GridLayout(1, 3, 12, 12));
        tables.setBackground(Theme.LIGHT);
        tables.add(wrapTable("Most popular rides", new JTable(popularModel)));
        tables.add(wrapTable("Revenue by day", new JTable(revenueModel)));
        tables.add(wrapTable("Customer activity", new JTable(customerModel)));

        center.add(tables, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(Theme.LIGHT);

        JButton refreshButton = new JButton("Refresh analysis");
        JButton manageRidesButton = new JButton("Add / Update / Delete rides");
        JButton logoutButton = new JButton("Logout");

        bottom.add(refreshButton);
        bottom.add(manageRidesButton);
        bottom.add(logoutButton);
        add(bottom, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> refreshEmployeeDashboard());
        manageRidesButton.addActionListener(e -> frame.showRideManagement());
        logoutButton.addActionListener(e -> frame.showWelcome());
    }

    private JLabel createStatLabel() {
        JLabel label = new JLabel("", JLabel.CENTER);
        label.setFont(Theme.SUBTITLE);
        label.setOpaque(true);
        label.setBackground(Theme.CARD);
        label.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(18, 8, 18, 8)
        ));
        return label;
    }

    private JPanel wrapTable(String title, JTable table) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Theme.CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        JLabel label = new JLabel(title, JLabel.CENTER);
        label.setFont(Theme.SUBTITLE);
        panel.add(label, BorderLayout.NORTH);
        panel.add(new javax.swing.JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    public void refreshEmployeeDashboard() {
        Employee employee = frame.getSession().getEmployee();

        if (employee == null) {
            titleLabel.setText("Employee Analysis Dashboard");
            return;
        }

        titleLabel.setText("Employee Analysis Dashboard - " + employee.getName() + " (" + employee.getRole() + ")");

        try {
            activeRidesLabel.setText("Active rides: " + reportDAO.countActiveRides());
            bookingsLabel.setText("Bookings: " + reportDAO.countBookings());
            customersLabel.setText("Customers: " + reportDAO.countCustomers());
            pendingLabel.setText("Pending: " + reportDAO.countPendingBookings());
            revenueLabel.setText("Revenue: " + MoneyUtils.format(reportDAO.totalRevenue()));

            popularModel.setRowCount(0);
            for (Map.Entry<String, Integer> entry : reportDAO.mostPopularRides().entrySet()) {
                popularModel.addRow(new Object[]{entry.getKey(), entry.getValue()});
            }

            revenueModel.setRowCount(0);
            for (Map.Entry<String, BigDecimal> entry : reportDAO.revenueByDay().entrySet()) {
                revenueModel.addRow(new Object[]{entry.getKey(), MoneyUtils.format(entry.getValue())});
            }

            customerModel.setRowCount(0);
            for (Map.Entry<String, BigDecimal> entry : reportDAO.customerActivity().entrySet()) {
                customerModel.addRow(new Object[]{entry.getKey(), MoneyUtils.format(entry.getValue())});
            }

        } catch (Exception e) {
            activeRidesLabel.setText("Database error");
            bookingsLabel.setText(e.getMessage());
            customersLabel.setText("");
            pendingLabel.setText("");
            revenueLabel.setText("");
        }
    }
}
