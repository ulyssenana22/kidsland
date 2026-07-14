package gui;

import model.BookingResult;
import model.CartItem;
import model.Employee;
import model.MemberCustomer;
import service.AuthResult;
import service.UserSession;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.util.ArrayList;
import java.util.List;

public class MainFrame extends JFrame {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel rootPanel = new JPanel(cardLayout);

    private final UserSession session = new UserSession();
    private final List<CartItem> cart = new ArrayList<>();

    private final WelcomePanel welcomePanel;
    private final LoginPanel memberLoginPanel;
    private final LoginPanel employeeLoginPanel;
    private final RideBrowserPanel rideBrowserPanel;
    private final CartPanel cartPanel;
    private final PaymentPanel paymentPanel;
    private final ConfirmationPanel confirmationPanel;
    private final DashboardPanel dashboardPanel;

    public MainFrame() {
        setTitle("KidsLand Ticket Booking Application");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        welcomePanel = new WelcomePanel(this);
        memberLoginPanel = new LoginPanel(this, "member");
        employeeLoginPanel = new LoginPanel(this, "employee");
        rideBrowserPanel = new RideBrowserPanel(this);
        cartPanel = new CartPanel(this);
        paymentPanel = new PaymentPanel(this);
        confirmationPanel = new ConfirmationPanel(this);
        dashboardPanel = new DashboardPanel(this);

        rootPanel.add(welcomePanel, "welcome");
        rootPanel.add(memberLoginPanel, "memberLogin");
        rootPanel.add(employeeLoginPanel, "employeeLogin");
        rootPanel.add(rideBrowserPanel, "rides");
        rootPanel.add(cartPanel, "cart");
        rootPanel.add(paymentPanel, "payment");
        rootPanel.add(confirmationPanel, "confirmation");
        rootPanel.add(dashboardPanel, "dashboard");

        add(rootPanel);
        showWelcome();
    }

    public UserSession getSession() { return session; }
    public List<CartItem> getCart() { return cart; }

    public void clearCart() {
        cart.clear();
    }

    public void showWelcome() {
        session.logout();
        cart.clear();
        cardLayout.show(rootPanel, "welcome");
    }

    public void showMemberLogin() {
        cardLayout.show(rootPanel, "memberLogin");
    }

    public void showEmployeeLogin() {
        cardLayout.show(rootPanel, "employeeLogin");
    }

    public void showDashboard(AuthResult result) {
        if ("employee".equals(result.getRole())) {
            session.loginEmployee((Employee) result.getUser());
            dashboardPanel.refreshEmployeeDashboard();
            cardLayout.show(rootPanel, "dashboard");
        } else if ("member".equals(result.getRole())) {
            session.loginCustomer((MemberCustomer) result.getUser());
            showRideBrowser();
        }
    }

    public void showRideBrowser() {
        rideBrowserPanel.refresh();
        cardLayout.show(rootPanel, "rides");
    }

    public void showCart() {
        cartPanel.refresh();
        cardLayout.show(rootPanel, "cart");
    }

    public void showPayment() {
        paymentPanel.refresh();
        cardLayout.show(rootPanel, "payment");
    }

    public void showConfirmation(BookingResult result) {
        confirmationPanel.setBookingResult(result);
        cardLayout.show(rootPanel, "confirmation");
    }
}
