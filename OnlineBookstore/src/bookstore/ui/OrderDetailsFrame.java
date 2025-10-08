// OrderDetailsFrame.java
package bookstore.ui;

import bookstore.dao.BookDAO;
import bookstore.dao.OrderDAO;
import bookstore.models.Book;
import bookstore.models.Order;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class OrderDetailsFrame extends JFrame {
    private final BookDAO bookDAO = new BookDAO();
    private final OrderDAO orderDAO = new OrderDAO();

    // Modern color palette
    private static final Color PRIMARY_COLOR = new Color(120, 63, 16);
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    private static final Color BACKGROUND_COLOR = new Color(249, 250, 251);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);

    public OrderDetailsFrame(int userId) {
        setTitle("My Orders - Bookstore");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Create main panel with gradient background
        JPanel mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(248, 250, 252);
                Color color2 = new Color(241, 245, 249);
                GradientPaint gp = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Create orders panel
        JPanel ordersPanel = createOrdersPanel(userId);
        mainPanel.add(ordersPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(CARD_COLOR);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)));

        JLabel titleLabel = new JLabel("Order History");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_PRIMARY);

        JLabel subtitleLabel = new JLabel("Your purchased books and order details");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_SECONDARY);

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(CARD_COLOR);
        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(subtitleLabel, BorderLayout.CENTER);

        headerPanel.add(titlePanel, BorderLayout.WEST);

        JButton backBtn = new JButton("\u2190 Home");
        styleHeaderButton(backBtn);
        backBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });

        headerPanel.add(backBtn, BorderLayout.EAST);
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

    private JPanel createOrdersPanel(int userId) {
        JPanel ordersPanel = new JPanel(new BorderLayout());
        ordersPanel.setBackground(BACKGROUND_COLOR);
        ordersPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        List<Order> orders = orderDAO.getOrdersByUser(userId);

        if (orders.isEmpty()) {
            ordersPanel.add(createEmptyStatePanel(), BorderLayout.CENTER);
            return ordersPanel;
        }

        // Create orders list
        JPanel ordersListPanel = new JPanel();
        ordersListPanel.setLayout(new BoxLayout(ordersListPanel, BoxLayout.Y_AXIS));
        ordersListPanel.setBackground(BACKGROUND_COLOR);

        double total = 0.0;
        int orderNumber = 1;

        for (Order order : orders) {
            Book book = bookDAO.getBookById(order.getBookId());
            if (book != null) {
                ordersListPanel.add(createOrderItemPanel(orderNumber, book, order.getQuantity()));
                total += book.getPrice() * order.getQuantity();
                ordersListPanel.add(Box.createRigidArea(new Dimension(0, 15)));
                orderNumber++;
            }
        }

        JScrollPane scrollPane = new JScrollPane(ordersListPanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        scrollPane.getViewport().setBackground(BACKGROUND_COLOR);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        // Create summary panel
        JPanel summaryPanel = createSummaryPanel(total, orders.size());

        ordersPanel.add(scrollPane, BorderLayout.CENTER);
        ordersPanel.add(summaryPanel, BorderLayout.SOUTH);

        return ordersPanel;
    }

    private JPanel createOrderItemPanel(int orderNumber, Book book, int quantity) {
        JPanel itemPanel = new JPanel(new BorderLayout());
        itemPanel.setBackground(CARD_COLOR);
        itemPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)));
        itemPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        // Left side - Book info
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(CARD_COLOR);

        JLabel titleLabel = new JLabel(book.getTitle());
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(TEXT_PRIMARY);

        JLabel authorLabel = new JLabel("by " + book.getAuthor());
        authorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        authorLabel.setForeground(TEXT_SECONDARY);
        authorLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));

        JLabel orderLabel = new JLabel("Order #" + orderNumber);
        orderLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        orderLabel.setForeground(PRIMARY_COLOR);

        infoPanel.add(orderLabel, BorderLayout.NORTH);
        infoPanel.add(titleLabel, BorderLayout.CENTER);
        infoPanel.add(authorLabel, BorderLayout.SOUTH);

        // Right side - Price and quantity
        JPanel detailsPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        detailsPanel.setBackground(CARD_COLOR);

        JLabel quantityLabel = new JLabel("Quantity: " + quantity);
        quantityLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        quantityLabel.setForeground(TEXT_SECONDARY);
        quantityLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel priceLabel = new JLabel(String.format("₹%.2f", book.getPrice() * quantity));
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        priceLabel.setForeground(SUCCESS_COLOR);
        priceLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        detailsPanel.add(quantityLabel);
        detailsPanel.add(priceLabel);

        itemPanel.add(infoPanel, BorderLayout.CENTER);
        itemPanel.add(detailsPanel, BorderLayout.EAST);

        return itemPanel;
    }

    private JPanel createSummaryPanel(double total, int itemCount) {
        JPanel summaryPanel = new JPanel(new BorderLayout());
        summaryPanel.setBackground(CARD_COLOR);
        summaryPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)));

        JLabel itemsLabel = new JLabel(itemCount + " items total");
        itemsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        itemsLabel.setForeground(TEXT_SECONDARY);

        JLabel totalLabel = new JLabel("Total: " + String.format("₹%.2f", total));
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        totalLabel.setForeground(SUCCESS_COLOR);

        summaryPanel.add(itemsLabel, BorderLayout.WEST);
        summaryPanel.add(totalLabel, BorderLayout.EAST);

        return summaryPanel;
    }

    private JPanel createEmptyStatePanel() {
        JPanel emptyPanel = new JPanel(new BorderLayout());
        emptyPanel.setBackground(BACKGROUND_COLOR);
        emptyPanel.setBorder(BorderFactory.createEmptyBorder(80, 20, 80, 20));

        JLabel emptyIcon = new JLabel("", SwingConstants.CENTER);
        emptyIcon.setFont(new Font("Segoe UI", Font.PLAIN, 64));
        emptyIcon.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel emptyTitle = new JLabel("No Orders Yet", SwingConstants.CENTER);
        emptyTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        emptyTitle.setForeground(TEXT_PRIMARY);
        emptyTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        JLabel emptySubtitle = new JLabel("Start shopping to see your orders here", SwingConstants.CENTER);
        emptySubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        emptySubtitle.setForeground(TEXT_SECONDARY);

        JButton shopButton = new JButton("Start Shopping");
        styleButton(shopButton, PRIMARY_COLOR);
        shopButton.setPreferredSize(new Dimension(200, 45));
        shopButton.setMaximumSize(new Dimension(200, 45));
        shopButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        shopButton.addActionListener(e -> dispose());

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.add(emptyIcon);
        contentPanel.add(emptyTitle);
        contentPanel.add(emptySubtitle);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        contentPanel.add(shopButton);

        emptyPanel.add(contentPanel, BorderLayout.CENTER);
        return emptyPanel;
    }

    private void styleButton(JButton button, Color backgroundColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(backgroundColor.darker()),
                BorderFactory.createEmptyBorder(12, 25, 12, 25)));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor);
            }
        });
    }
}