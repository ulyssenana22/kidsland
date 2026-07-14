package gui;

import dao.RideDAO;
import model.Ride;
import util.MoneyUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class RideManagementPanel extends JPanel {
    private final MainFrame frame;
    private final RideDAO rideDAO = new RideDAO();

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"ID", "Name", "Type", "Min height", "Capacity", "Duration", "Price", "Status", "Image"}, 0
    );
    private final JTable table = new JTable(tableModel);

    private final JTextField idField = new JTextField(6);
    private final JTextField nameField = new JTextField(18);
    private final JTextField typeField = new JTextField(12);
    private final JTextField minHeightField = new JTextField(8);
    private final JTextField capacityField = new JTextField(8);
    private final JTextField durationField = new JTextField(8);
    private final JTextField priceField = new JTextField(8);
    private final JComboBox<String> statusCombo = new JComboBox<>(new String[]{"active", "maintenance", "closed"});
    private final JTextField imageField = new JTextField(16);
    private final JTextArea descriptionArea = new JTextArea(4, 22);

    public RideManagementPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(14, 14));
        setBackground(Theme.LIGHT);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Ride Management - Add, Update and Delete", JLabel.CENTER);
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.BLUE);
        add(title, BorderLayout.NORTH);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buildForm(), BorderLayout.EAST);
        add(buildButtons(), BorderLayout.SOUTH);

        idField.setEditable(false);
        table.getSelectionModel().addListSelectionListener(e -> fillFormFromSelection());
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Theme.CARD);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        addField(form, gbc, "ID", idField);
        addField(form, gbc, "Name", nameField);
        addField(form, gbc, "Type", typeField);
        addField(form, gbc, "Min height", minHeightField);
        addField(form, gbc, "Capacity", capacityField);
        addField(form, gbc, "Duration", durationField);
        addField(form, gbc, "Price", priceField);
        addField(form, gbc, "Status", statusCombo);
        addField(form, gbc, "Image", imageField);

        gbc.gridx = 0;
        gbc.gridy++;
        form.add(new JLabel("Description"), gbc);
        gbc.gridx = 1;
        form.add(new JScrollPane(descriptionArea), gbc);

        return form;
    }

    private void addField(JPanel form, GridBagConstraints gbc, String label, java.awt.Component field) {
        gbc.gridx = 0;
        form.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        form.add(field, gbc);
        gbc.gridy++;
    }

    private JPanel buildButtons() {
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.setBackground(Theme.LIGHT);

        JButton newButton = new JButton("Clear form");
        JButton addButton = new JButton("Add ride");
        JButton updateButton = new JButton("Update ride");
        JButton deleteButton = new JButton("Delete ride");
        JButton backButton = new JButton("Back to dashboard");

        buttons.add(newButton);
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(backButton);

        newButton.addActionListener(e -> clearForm());
        addButton.addActionListener(e -> addRide());
        updateButton.addActionListener(e -> updateRide());
        deleteButton.addActionListener(e -> deleteRide());
        backButton.addActionListener(e -> frame.showEmployeeDashboard());

        return buttons;
    }

    public void refresh() {
        tableModel.setRowCount(0);

        try {
            List<Ride> rides = rideDAO.findAllRides();

            for (Ride ride : rides) {
                tableModel.addRow(new Object[]{
                        ride.getRideId(),
                        ride.getName(),
                        ride.getType(),
                        ride.getMinHeightCm(),
                        ride.getMaxCapacity(),
                        ride.getDurationMinutes(),
                        MoneyUtils.format(ride.getBasePrice()),
                        ride.getStatus(),
                        ride.getImagePath()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Could not load rides: " + e.getMessage());
        }
    }

    private void fillFormFromSelection() {
        int row = table.getSelectedRow();
        if (row < 0) return;

        idField.setText(tableModel.getValueAt(row, 0).toString());
        nameField.setText(tableModel.getValueAt(row, 1).toString());
        typeField.setText(tableModel.getValueAt(row, 2).toString());
        minHeightField.setText(tableModel.getValueAt(row, 3).toString());
        capacityField.setText(tableModel.getValueAt(row, 4).toString());
        durationField.setText(tableModel.getValueAt(row, 5).toString());
        priceField.setText(tableModel.getValueAt(row, 6).toString().replace("£", "").replace(",", ""));
        statusCombo.setSelectedItem(tableModel.getValueAt(row, 7).toString());
        imageField.setText(tableModel.getValueAt(row, 8).toString());
        descriptionArea.setText("Update the ride description here.");
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        typeField.setText("");
        minHeightField.setText("");
        capacityField.setText("");
        durationField.setText("");
        priceField.setText("");
        statusCombo.setSelectedItem("active");
        imageField.setText("roller_coaster.png");
        descriptionArea.setText("");
        table.clearSelection();
    }

    private Ride readRideFromForm(boolean requireId) {
        int id = 0;
        if (requireId) {
            id = Integer.parseInt(idField.getText().trim());
        }

        return new Ride(
                id,
                nameField.getText().trim(),
                descriptionArea.getText().trim(),
                typeField.getText().trim(),
                Integer.parseInt(minHeightField.getText().trim()),
                Integer.parseInt(capacityField.getText().trim()),
                Integer.parseInt(durationField.getText().trim()),
                new BigDecimal(priceField.getText().trim()),
                statusCombo.getSelectedItem().toString(),
                imageField.getText().trim()
        );
    }

    private void addRide() {
        try {
            rideDAO.insertRide(readRideFromForm(false));
            JOptionPane.showMessageDialog(this, "Ride added successfully.");
            clearForm();
            refresh();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Add failed: " + e.getMessage());
        }
    }

    private void updateRide() {
        try {
            if (idField.getText().trim().isBlank()) {
                JOptionPane.showMessageDialog(this, "Select a ride first.");
                return;
            }
            rideDAO.updateRide(readRideFromForm(true));
            JOptionPane.showMessageDialog(this, "Ride updated successfully.");
            refresh();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Update failed: " + e.getMessage());
        }
    }

    private void deleteRide() {
        try {
            if (idField.getText().trim().isBlank()) {
                JOptionPane.showMessageDialog(this, "Select a ride first.");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Do you really want to delete this ride? If it is already used in bookings, it will be marked as closed.",
                    "Confirm delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                rideDAO.deleteRide(Integer.parseInt(idField.getText().trim()));
                JOptionPane.showMessageDialog(this, "Ride deleted or marked as closed.");
                clearForm();
                refresh();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Delete failed: " + e.getMessage());
        }
    }
}
