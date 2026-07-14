package service;

import dao.BookingDAO;
import dao.CustomerDAO;
import dao.DatabaseConnection;
import dao.PaymentDAO;
import model.BookingResult;
import model.CartItem;
import model.Customer;
import model.GuestCustomer;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.List;

public class CheckoutService {
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final BookingDAO bookingDAO = new BookingDAO();
    private final PaymentDAO paymentDAO = new PaymentDAO();

    public BigDecimal calculateTotal(List<CartItem> items, double discountPercentage) {
        return items.stream()
                .map(item -> item.getSubtotal(discountPercentage))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BookingResult checkout(UserSession session,
                                  List<CartItem> cart,
                                  String guestName,
                                  String guestEmail,
                                  String guestPhone,
                                  String paymentMethod) {
        if (cart == null || cart.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }

        Customer customer = session.getCustomer();

        if (customer == null) {
            GuestCustomer guest = customerDAO.createGuest(guestName, guestEmail, guestPhone);
            customer = guest;
            session.loginCustomer(guest);
        }

        double discount = session.getDiscountPercentage();
        BigDecimal total = calculateTotal(cart, discount);

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            int bookingId = bookingDAO.createBooking(conn, customer, total);
            bookingDAO.createBookingItems(conn, bookingId, cart, discount);
            bookingDAO.decrementAvailability(conn, cart);
            paymentDAO.createPayment(conn, bookingId, total, paymentMethod);

            conn.commit();
            return new BookingResult(bookingId, total, "success");

        } catch (Exception e) {
            throw new RuntimeException("Checkout failed: " + e.getMessage(), e);
        }
    }
}
