package gui;

import model.CartItem;
import util.MoneyUtils;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.math.BigDecimal;

public class CartPanel extends JPanel {
    private final MainFrame frame;
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"Ride", "Date", "Time", "Qty", "Unit price", "Discount", "Subtotal"}, 0
    );
    private final JLabel totalLabel = new JLabel("Total: £0.00");

    public CartPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(12, 12));
        setBackground(Theme.LIGHT);
        setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JLabel title = new JLabel("Booking Cart");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.BLUE);
        add(title, BorderLayout.NORTH);

        JTable table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(Theme.LIGHT);

        JButton backButton = new JButton("Back to rides");
        JButton clearButton = new JButton("Clear cart");
        JButton paymentButton = new JButton("Proceed to payment");

        bottom.add(totalLabel);
        bottom.add(backButton);
        bottom.add(clearButton);
        bottom.add(paymentButton);

        add(bottom, BorderLayout.SOUTH);

        backButton.addActionListener(e -> frame.showRideBrowser());
        clearButton.addActionListener(e -> {
            frame.clearCart();
            refresh();
        });
        paymentButton.addActionListener(e -> frame.showPayment());
    }

    public void refresh() {
        tableModel.setRowCount(0);

        double discount = frame.getSession().getDiscountPercentage();
        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : frame.getCart()) {
            BigDecimal subtotal = item.getSubtotal(discount);
            total = total.add(subtotal);

            tableModel.addRow(new Object[]{
                    item.getRideOption().getRide().getName(),
                    item.getRideOption().getAvailableDate(),
                    item.getRideOption().getTimeSlot(),
                    item.getQuantity(),
                    MoneyUtils.format(item.getRideOption().getRide().getBasePrice()),
                    MoneyUtils.format(item.getDiscountAmount(discount)),
                    MoneyUtils.format(subtotal)
            });
        }

        totalLabel.setText("Total: " + MoneyUtils.format(total) + " | Discount: " + discount + "%");
    }
}
