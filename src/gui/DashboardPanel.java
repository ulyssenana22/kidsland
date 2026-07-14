package gui;

import dao.ReportDAO;
import model.Employee;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Map;

public class DashboardPanel extends JPanel {
    private final MainFrame frame;
    private final ReportDAO reportDAO = new ReportDAO();

    private final JLabel titleLabel = new JLabel("", JLabel.CENTER);
    private final JLabel activeRidesLabel = new JLabel("", JLabel.CENTER);
    private final JLabel bookingsLabel = new JLabel("", JLabel.CENTER);
    private final JLabel revenueLabel = new JLabel("", JLabel.CENTER);
    private final DefaultTableModel tableModel = new DefaultTableModel(new Object[]{"Ride", "Tickets sold"}, 0);

    public DashboardPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(18, 18));
        setBackground(Theme.LIGHT);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        titleLabel.setFont(Theme.TITLE);
        titleLabel.setForeground(Theme.BLUE);
        add(titleLabel, BorderLayout.NORTH);

        JPanel stats = new JPanel(new GridLayout(1, 3, 16, 16));
        stats.setBackground(Theme.LIGHT);

        activeRidesLabel.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        bookingsLabel.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        revenueLabel.setBorder(BorderFactory.createLineBorder(Theme.BORDER));

        stats.add(activeRidesLabel);
        stats.add(bookingsLabel);
        stats.add(revenueLabel);

        add(stats, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(10, 10));
        bottom.setBackground(Theme.LIGHT);

        JLabel popularTitle = new JLabel("Most popular rides", JLabel.CENTER);
        popularTitle.setFont(Theme.SUBTITLE);
        bottom.add(popularTitle, BorderLayout.NORTH);
        bottom.add(new JTable(tableModel), BorderLayout.CENTER);

        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> frame.showWelcome());
        bottom.add(logoutButton, BorderLayout.SOUTH);

        add(bottom, BorderLayout.SOUTH);
    }

    public void refreshEmployeeDashboard() {
        Employee employee = frame.getSession().getEmployee();

        if (employee == null) {
            titleLabel.setText("Employee Dashboard");
            return;
        }

        titleLabel.setText("Employee Dashboard - " + employee.getName() + " (" + employee.getRole() + ")");

        try {
            activeRidesLabel.setText("Active rides: " + reportDAO.countActiveRides());
            bookingsLabel.setText("Total bookings: " + reportDAO.countBookings());
            revenueLabel.setText("Revenue: £" + reportDAO.totalRevenue());

            tableModel.setRowCount(0);
            for (Map.Entry<String, Integer> entry : reportDAO.mostPopularRides().entrySet()) {
                tableModel.addRow(new Object[]{entry.getKey(), entry.getValue()});
            }

        } catch (Exception e) {
            activeRidesLabel.setText("Database error");
            bookingsLabel.setText(e.getMessage());
            revenueLabel.setText("");
        }
    }
}
