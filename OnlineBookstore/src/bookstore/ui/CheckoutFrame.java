package bookstore.ui;

import bookstore.dao.BookDAO;
import bookstore.dao.OrderDAO;
import bookstore.models.Book;
import bookstore.models.Order;
import bookstore.models.User;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CheckoutFrame extends JFrame {
    private final BookDAO bookDAO = new BookDAO();
    private final OrderDAO orderDAO = new OrderDAO();

    private static final Color PRIMARY_COLOR = new Color(120, 63, 16);
    private static final Color SECONDARY_COLOR = new Color(153, 101, 21);
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    private static final Color HOVER_COLOR = new Color(210, 180, 140);
    private static final Color SUCCESS_HOVER = new Color(22, 163, 74);
    private static final Color BACKGROUND_COLOR = new Color(249, 250, 251);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);

    public CheckoutFrame(List<Integer> cart, User user) {
        setTitle("Checkout - Online Bookstore");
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

        // Calculate order details
        List<Book> items = new ArrayList<>();
        double total = 0.0;
        for (Integer id : cart) {
            Book b = bookDAO.getBookById(id);
            if (b != null) {
                items.add(b);
                total += b.getPrice();
            }
        }
        final double finalTotal = total;

        // Header
        add(createHeaderPanel(user), BorderLayout.NORTH);

        // Main content
        add(createContentPanel(items), BorderLayout.CENTER);

        // Footer with total and actions
        add(createFooterPanel(cart, user, items, finalTotal), BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel(User user) {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(CARD_COLOR);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)));

        // Title
        JLabel titleLabel = new JLabel("Checkout");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(TEXT_PRIMARY);

        // User info
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        userPanel.setBackground(CARD_COLOR);

        JLabel userLabel = new JLabel("Customer: " + (user != null ? user.getUsername() : "Guest"));
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        userLabel.setForeground(TEXT_SECONDARY);

        userPanel.add(userLabel);

        headerPanel.add(titleLabel, BorderLayout.WEST);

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

    private JPanel createContentPanel(List<Book> items) {
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Order summary title
        JLabel summaryLabel = new JLabel("Order Summary");
        summaryLabel.setFont(new Font("Arial", Font.BOLD, 18));
        summaryLabel.setForeground(TEXT_PRIMARY);
        summaryLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(BACKGROUND_COLOR);
        titlePanel.add(summaryLabel, BorderLayout.WEST);

        JLabel itemCountLabel = new JLabel(items.size() + " items");
        itemCountLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        itemCountLabel.setForeground(TEXT_SECONDARY);
        titlePanel.add(itemCountLabel, BorderLayout.EAST);

        contentPanel.add(titlePanel, BorderLayout.NORTH);

        // Items list
        DefaultListModel<String> model = new DefaultListModel<>();
        for (Book b : items) {
            model.addElement(String.format("%s - ₹%.2f", b.getTitle(), b.getPrice()));
        }

        JList<String> list = new JList<>(model);
        list.setFont(new Font("Arial", Font.PLAIN, 14));
        list.setBackground(CARD_COLOR);
        list.setSelectionBackground(new Color(245, 236, 224));
        list.setSelectionForeground(new Color(80, 48, 25));
        list.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        list.setFixedCellHeight(50);

        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        scrollPane.getViewport().setBackground(CARD_COLOR);

        contentPanel.add(scrollPane, BorderLayout.CENTER);

        return contentPanel;
    }

    private JPanel createFooterPanel(List<Integer> cart, User user, List<Book> items, double total) {
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(CARD_COLOR);
        footerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)));

        // Total section
        JPanel totalPanel = new JPanel();
        totalPanel.setLayout(new BoxLayout(totalPanel, BoxLayout.Y_AXIS));
        totalPanel.setBackground(CARD_COLOR);

        JLabel subtotalLabel = new JLabel("Subtotal: ₹" + String.format("%.2f", total));
        subtotalLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtotalLabel.setForeground(TEXT_SECONDARY);
        subtotalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel totalLabel = new JLabel("Total: ₹" + String.format("%.2f", total));
        totalLabel.setFont(new Font("Arial", Font.BOLD, 22));
        totalLabel.setForeground(PRIMARY_COLOR);
        totalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        totalLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));

        totalPanel.add(subtotalLabel);
        totalPanel.add(totalLabel);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        buttonPanel.setBackground(CARD_COLOR);

        JButton cancelBtn = new JButton("← Back to Cart");
        cancelBtn.setForeground(Color.BLACK);
        cancelBtn.setFont(new Font("Arial", Font.PLAIN, 14));
        cancelBtn.setForeground(TEXT_SECONDARY);
        cancelBtn.setBackground(BACKGROUND_COLOR);
        cancelBtn.setPreferredSize(new Dimension(140, 45));
        cancelBtn.setBorderPainted(false);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        cancelBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                cancelBtn.setBackground(new Color(229, 231, 235));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                cancelBtn.setBackground(BACKGROUND_COLOR);
            }
        });

        JButton placeOrderBtn = new JButton("Place Order");
        placeOrderBtn.setForeground(Color.BLACK);
        placeOrderBtn.setFont(new Font("Arial", Font.BOLD, 15));
        placeOrderBtn.setForeground(Color.WHITE);
        placeOrderBtn.setBackground(SUCCESS_COLOR);
        placeOrderBtn.setPreferredSize(new Dimension(160, 45));
        placeOrderBtn.setBorderPainted(false);
        placeOrderBtn.setFocusPainted(false);
        placeOrderBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        placeOrderBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                placeOrderBtn.setBackground(SUCCESS_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                placeOrderBtn.setBackground(SUCCESS_COLOR);
            }
        });

        buttonPanel.add(cancelBtn);
        buttonPanel.add(placeOrderBtn);

        footerPanel.add(totalPanel, BorderLayout.WEST);
        footerPanel.add(buttonPanel, BorderLayout.EAST);

        // Button actions
        cancelBtn.addActionListener(e -> {
            new CartFrame(cart, user).setVisible(true);
            dispose();
        });

        placeOrderBtn.addActionListener(e -> {
            // Show loading dialog
            placeOrderBtn.setEnabled(false);
            placeOrderBtn.setText("Processing...");

            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                @Override
                protected Boolean doInBackground() {
                    boolean success = true;
                    for (Book b : items) {
                        Order order = new Order(0, user.getId(), b.getId(), 1);
                        if (!orderDAO.addOrder(order)) {
                            success = false;
                            break;
                        }
                    }
                    return success;
                }

                @Override
                protected void done() {
                    try {
                        boolean success = get();
                        if (success) {
                            showSuccessDialog();
                            cart.clear();
                            dispose();
                            // Show order details
                            OrderDetailsFrame odf = new OrderDetailsFrame(user.getId());
                            odf.setLocationRelativeTo(null);
                            odf.setVisible(true);
                        } else {
                            placeOrderBtn.setEnabled(true);
                            placeOrderBtn.setText("Place Order");
                            JOptionPane.showMessageDialog(CheckoutFrame.this,
                                    "Failed to place order. Please try again.",
                                    "Order Failed",
                                    JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            };

            worker.execute();
        });

        return footerPanel;
    }

    private void showSuccessDialog() {
        JOptionPane.showMessageDialog(this,
                "Your order has been placed successfully!\nThank you for shopping with us.",
                "Order Confirmed",
                JOptionPane.INFORMATION_MESSAGE);
    }
}