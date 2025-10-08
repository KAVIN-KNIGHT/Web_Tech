package bookstore.ui;

import bookstore.services.AuthService;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    // role selection removed - all new registrants are customers
    private final AuthService authService = new AuthService();

    private static final Color PRIMARY_COLOR = new Color(120, 63, 16);
    private static final Color SECONDARY_COLOR = new Color(153, 101, 21);
    private static final Color BACKGROUND_COLOR = new Color(249, 250, 251);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color HOVER_COLOR = new Color(210, 180, 140);
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);

    public RegisterFrame() {
        setTitle("Register - Online Bookstore");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        getContentPane().setBackground(BACKGROUND_COLOR);
        setLayout(new GridBagLayout());

        JPanel registerCard = createRegisterCard();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        add(registerCard, gbc);
    }

    private JPanel createRegisterCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                BorderFactory.createEmptyBorder(40, 50, 40, 50)));
        card.setPreferredSize(new Dimension(400, 550));

        // Header
        JLabel titleLabel = new JLabel("Create Account");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Join our bookstore community");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(8, 0, 30, 0));

        card.add(titleLabel);
        card.add(subtitleLabel);

        // Username field (centered)
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 13));
        usernameLabel.setForeground(TEXT_PRIMARY);
        usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        usernameLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setPreferredSize(new Dimension(300, 40));
        usernameField.setMaximumSize(new Dimension(300, 40));
        usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        card.add(usernameLabel);
        card.add(usernameField);
        card.add(Box.createRigidArea(new Dimension(0, 20)));

        // Password field
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 13));
        passwordLabel.setForeground(TEXT_PRIMARY);
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setPreferredSize(new Dimension(300, 40));
        passwordField.setMaximumSize(new Dimension(300, 40));
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        card.add(passwordLabel);
        card.add(passwordField);
        card.add(Box.createRigidArea(new Dimension(0, 20)));

        // small spacer instead of role selector (registrations default to 'customer')
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        // Register button
        JButton registerBtn = new JButton("Create Account");
        registerBtn.setForeground(Color.BLACK);
        registerBtn.setFont(new Font("Arial", Font.BOLD, 15));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setBackground(PRIMARY_COLOR);
        registerBtn.setPreferredSize(new Dimension(300, 45));
        registerBtn.setMaximumSize(new Dimension(300, 45));
        registerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerBtn.setBorderPainted(false);
        registerBtn.setFocusPainted(false);
        registerBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        registerBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                registerBtn.setBackground(HOVER_COLOR);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                registerBtn.setBackground(PRIMARY_COLOR);
            }
        });

        registerBtn.addActionListener(e -> handleRegister());

        card.add(registerBtn);
        card.add(Box.createRigidArea(new Dimension(0, 20)));

        // Already have account section
        JPanel loginPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        loginPanel.setBackground(CARD_COLOR);
        loginPanel.setMaximumSize(new Dimension(300, 40));

        JLabel haveAccountLabel = new JLabel("Already have an account?");
        haveAccountLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        haveAccountLabel.setForeground(TEXT_SECONDARY);

        JButton loginLink = new JButton("Login");
        loginLink.setForeground(Color.BLACK);
        loginLink.setFont(new Font("Arial", Font.BOLD, 13));
        loginLink.setForeground(PRIMARY_COLOR);
        loginLink.setBackground(CARD_COLOR);
        loginLink.setBorderPainted(false);
        loginLink.setFocusPainted(false);
        loginLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginLink.setContentAreaFilled(false);

        loginLink.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginLink.setForeground(HOVER_COLOR.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginLink.setForeground(PRIMARY_COLOR);
            }
        });

        loginLink.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        loginPanel.add(haveAccountLabel);
        loginPanel.add(loginLink);
        card.add(loginPanel);

        return card;
    }

    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        // all new registrations are customers
        String role = "customer";

        if (username.isEmpty() || password.isEmpty()) {
            showErrorDialog("Please fill in all fields.");
            return;
        }

        if (password.length() < 6) {
            showErrorDialog("Password must be at least 6 characters long.");
            return;
        }

        boolean success = authService.register(username, password, role);
        if (success) {
            showSuccessDialog("Account created successfully! Please login.");
            new LoginFrame().setVisible(true);
            dispose();
        } else {
            showErrorDialog("Registration failed. Username may already exist.");
        }
    }

    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Registration Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showSuccessDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}