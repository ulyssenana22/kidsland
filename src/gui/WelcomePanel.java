package gui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class WelcomePanel extends JPanel {
    public WelcomePanel(MainFrame frame) {
        setLayout(new BorderLayout(25, 25));
        setBackground(Theme.LIGHT);
        setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        JLabel title = new JLabel("KidsLand Theme Park", JLabel.CENTER);
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.BLUE);
        add(title, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 20));
        cards.setBackground(Theme.LIGHT);

        JButton browseButton = new JButton("<html><b>Browse Rides</b><br>No login required</html>");
        JButton memberLoginButton = new JButton("<html><b>Member Login</b><br>Book with discounts</html>");
        JButton employeeLoginButton = new JButton("<html><b>Employee Login</b><br>Dashboard and reporting</html>");

        browseButton.addActionListener(e -> frame.showRideBrowser());
        memberLoginButton.addActionListener(e -> frame.showMemberLogin());
        employeeLoginButton.addActionListener(e -> frame.showEmployeeLogin());

        cards.add(browseButton);
        cards.add(memberLoginButton);
        cards.add(employeeLoginButton);
        add(cards, BorderLayout.CENTER);

        JLabel footer = new JLabel("Week 3 UI: ride browser, criteria selection, cart, payment and confirmation", JLabel.CENTER);
        footer.setFont(Theme.BODY);
        footer.setForeground(Theme.DARK);
        add(footer, BorderLayout.SOUTH);
    }
}
