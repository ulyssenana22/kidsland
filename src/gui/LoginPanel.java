package gui;

import service.AuthResult;
import service.AuthService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class LoginPanel extends JPanel {
    private final AuthService authService = new AuthService();

    public LoginPanel(MainFrame frame, String expectedRole) {
        setLayout(new GridBagLayout());
        setBackground(Theme.LIGHT);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Theme.CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel(expectedRole.equals("employee") ? "Employee Login" : "Member Login", JLabel.CENTER);
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.BLUE);

        JTextField emailField = new JTextField(25);
        JPasswordField passwordField = new JPasswordField(25);
        JLabel messageLabel = new JLabel(" ");

        JButton loginButton = new JButton("Login");
        JButton backButton = new JButton("Back");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        card.add(emailField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        card.add(passwordField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        card.add(backButton, gbc);

        gbc.gridx = 1;
        card.add(loginButton, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        card.add(messageLabel, gbc);

        add(card);

        backButton.addActionListener(e -> frame.showWelcome());

        loginButton.addActionListener(e -> {
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());

            try {
                AuthResult result = authService.login(email, password);

                if (!result.isSuccess()) {
                    messageLabel.setText("Invalid email or password.");
                    return;
                }

                if (!result.getRole().equals(expectedRole)) {
                    messageLabel.setText("This account is not a " + expectedRole + " account.");
                    return;
                }

                frame.showDashboard(result);

            } catch (Exception ex) {
                messageLabel.setText("Database error: " + ex.getMessage());
            }
        });
    }
}
