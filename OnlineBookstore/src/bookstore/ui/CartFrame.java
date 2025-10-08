package bookstore.ui;

import bookstore.models.User;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;

public class CartFrame extends JFrame {
    private static final Color PRIMARY_COLOR = new Color(120, 63, 16);
    private static final Color SECONDARY_COLOR = new Color(153, 101, 21);
    private static final Color BACKGROUND_COLOR = new Color(249, 250, 251);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);

    public CartFrame(List<Integer> cart, User user) {
        setTitle("Shopping Cart - Online Bookstore");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        getContentPane().setBackground(BACKGROUND_COLOR);
        setLayout(new BorderLayout());

        // Header Panel
        JPanel headerPanel = createHeaderPanel(user);
        add(headerPanel, BorderLayout.NORTH);

        // Cart Content
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        contentPanel.add(new CartPanel(cart), BorderLayout.CENTER);
        add(contentPanel, BorderLayout.CENTER);

        // Bottom Action Panel (Checkout)
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BACKGROUND_COLOR);
        bottomPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR),
                BorderFactory.createEmptyBorder(15, 25, 15, 25)));

        JLabel itemsLabel = new JLabel("Items in cart: ");
        itemsLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        itemsLabel.setForeground(TEXT_SECONDARY);

        JLabel countLabel = new JLabel(String.valueOf(cart.size()));
        countLabel.setFont(new Font("Arial", Font.BOLD, 16));
        countLabel.setForeground(PRIMARY_COLOR);

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT));
        left.setBackground(CARD_COLOR);
        left.add(itemsLabel);
        left.add(countLabel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(CARD_COLOR);

        JButton checkoutBtn = new JButton("Proceed to Checkout ");
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setFont(new Font("Arial", Font.BOLD, 15));
        checkoutBtn.setBackground(PRIMARY_COLOR);
        checkoutBtn.setPreferredSize(new Dimension(220, 45));
        checkoutBtn.setBorderPainted(false);
        checkoutBtn.setFocusPainted(false);
        checkoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        checkoutBtn.addActionListener(ev -> {
            if (cart.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Your cart is empty. Please add some books first!",
                        "Empty Cart",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (user == null) {
                JOptionPane.showMessageDialog(this,
                        "Please login to proceed with checkout.",
                        "Login Required",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            CheckoutFrame cf = new CheckoutFrame(cart, user);
            cf.setLocationRelativeTo(this);
            cf.setVisible(true);
            this.dispose();
        });

        buttonPanel.add(checkoutBtn);

        bottomPanel.add(left, BorderLayout.WEST);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel(User user) {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(CARD_COLOR);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)));

        // Title
        JLabel titleLabel = new JLabel("Your Shopping Cart");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_PRIMARY);

        // User info
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        userPanel.setBackground(CARD_COLOR);

        JLabel userLabel = new JLabel(user != null ? user.getUsername() : "Guest");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setForeground(PRIMARY_COLOR);
        // user icon removed for simplicity
        userPanel.add(userLabel);

        headerPanel.add(titleLabel, BorderLayout.WEST);

        // Back button to Home
        JButton backBtn = new JButton("\u2190 Home");
        styleHeaderButton(backBtn);
        backBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });

        JPanel eastPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        eastPanel.setBackground(CARD_COLOR);
        eastPanel.add(userPanel);
        eastPanel.add(backBtn);
        headerPanel.add(eastPanel, BorderLayout.EAST);

        return headerPanel;
    }

    private void styleHeaderButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(new Color(120, 63, 16));
        button.setForeground(Color.BLACK);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(120, 63, 16).darker()),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private JPanel createBottomPanel(List<Integer> cart, User user) {
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(CARD_COLOR);
        bottomPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)));

        // Cart summary on the left
        JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        summaryPanel.setBackground(CARD_COLOR);

        JLabel itemsLabel = new JLabel("Items in cart: ");
        itemsLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        itemsLabel.setForeground(TEXT_SECONDARY);

        JLabel countLabel = new JLabel(String.valueOf(cart.size()));
        countLabel.setFont(new Font("Arial", Font.BOLD, 16));
        countLabel.setForeground(PRIMARY_COLOR);

        summaryPanel.add(itemsLabel);
        summaryPanel.add(countLabel);

        // Checkout button on the right
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(CARD_COLOR);

        JButton checkoutBtn = new JButton("Proceed to Checkout →");
        checkoutBtn.setForeground(Color.BLACK);
        checkoutBtn.setFont(new Font("Arial", Font.BOLD, 15));
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setBackground(PRIMARY_COLOR);
        checkoutBtn.setPreferredSize(new Dimension(220, 45));
        checkoutBtn.setBorderPainted(false);
        checkoutBtn.setFocusPainted(false);
        checkoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        checkoutBtn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));

        checkoutBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                checkoutBtn.setBackground(SECONDARY_COLOR);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                checkoutBtn.setBackground(PRIMARY_COLOR);
            }
        });

        checkoutBtn.addActionListener(ev -> {
            if (cart.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Your cart is empty. Please add some books first!",
                        "Empty Cart",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (user == null) {
                JOptionPane.showMessageDialog(this,
                        "Please login to proceed with checkout.",
                        "Login Required",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            CheckoutFrame cf = new CheckoutFrame(cart, user);
            cf.setLocationRelativeTo(this);
            cf.setVisible(true);
            this.dispose();
        });

        buttonPanel.add(checkoutBtn);

        bottomPanel.add(summaryPanel, BorderLayout.WEST);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        return bottomPanel;
    }
}