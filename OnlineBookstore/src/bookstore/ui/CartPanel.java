package bookstore.ui;

import bookstore.dao.BookDAO;
import bookstore.models.Book;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;

public class CartPanel extends JPanel {
    private static final Color PRIMARY_COLOR = new Color(120, 63, 16);
    private static final Color SECONDARY_COLOR = new Color(153, 101, 21);
    private static final Color DANGER_COLOR = new Color(239, 68, 68);
    private static final Color DANGER_HOVER = new Color(220, 38, 38);
    private static final Color BACKGROUND_COLOR = new Color(249, 250, 251);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);

    private final List<Integer> cart;
    private final BookDAO bookDAO = new BookDAO();
    private JLabel itemCountLabel;
    private JPanel itemsContainer;

    public CartPanel(List<Integer> cart) {
        this.cart = cart;
        setLayout(new BorderLayout(15, 15));
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(BACKGROUND_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JLabel titleLabel = new JLabel("Shopping Cart");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(TEXT_PRIMARY);

        itemCountLabel = new JLabel(cart.size() + " items");
        itemCountLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        itemCountLabel.setForeground(TEXT_SECONDARY);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(itemCountLabel, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // Items container (each item with remove button)
        itemsContainer = new JPanel();
        itemsContainer.setLayout(new BoxLayout(itemsContainer, BoxLayout.Y_AXIS));
        itemsContainer.setBackground(BACKGROUND_COLOR);

        JScrollPane scrollPane = new JScrollPane(itemsContainer);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        scrollPane.getViewport().setBackground(BACKGROUND_COLOR);

        add(scrollPane, BorderLayout.CENTER);

        // Action buttons panel (only Clear Cart here; Checkout is provided by
        // CartFrame)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        JButton clearBtn = createButton("Clear Cart", DANGER_COLOR, DANGER_HOVER, false);
        buttonPanel.add(clearBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // Button actions
        clearBtn.addActionListener(e -> {
            if (cart.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Cart is already empty.",
                        "Information",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to clear the cart?",
                    "Confirm Clear",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                cart.clear();
                refreshItems();
                JOptionPane.showMessageDialog(this,
                        "Cart cleared successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        refreshItems();
    }

    private void refreshItems() {
        itemsContainer.removeAll();
        if (cart.isEmpty()) {
            JPanel empty = new JPanel(new BorderLayout());
            empty.setBackground(BACKGROUND_COLOR);
            JLabel lbl = new JLabel("Your cart is empty.");
            lbl.setFont(new Font("Arial", Font.PLAIN, 16));
            lbl.setForeground(TEXT_SECONDARY);
            lbl.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            empty.add(lbl, BorderLayout.CENTER);
            itemsContainer.add(empty);
        } else {
            for (Integer id : cart.toArray(new Integer[0])) {
                JPanel row = new JPanel(new BorderLayout());
                row.setBackground(CARD_COLOR);
                row.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER_COLOR),
                        BorderFactory.createEmptyBorder(10, 10, 10, 10)));
                row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

                Book b = bookDAO.getBookById(id);
                String title = b != null ? b.getTitle() : "Book ID: " + id;
                String subtitle = b != null ? b.getAuthor() : "";

                JPanel info = new JPanel(new BorderLayout());
                info.setBackground(CARD_COLOR);
                JLabel titleLbl = new JLabel(title);
                titleLbl.setFont(new Font("Arial", Font.BOLD, 14));
                titleLbl.setForeground(TEXT_PRIMARY);

                JLabel subLbl = new JLabel(subtitle);
                subLbl.setFont(new Font("Arial", Font.PLAIN, 12));
                subLbl.setForeground(TEXT_SECONDARY);

                info.add(titleLbl, BorderLayout.NORTH);
                info.add(subLbl, BorderLayout.SOUTH);

                JButton removeBtn = createButton("Remove", DANGER_COLOR, DANGER_HOVER, false);
                removeBtn.setPreferredSize(new Dimension(100, 34));
                removeBtn.addActionListener(ev -> {
                    cart.remove(Integer.valueOf(id));
                    refreshItems();
                });

                JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT));
                right.setBackground(CARD_COLOR);
                right.add(removeBtn);

                row.add(info, BorderLayout.CENTER);
                row.add(right, BorderLayout.EAST);

                itemsContainer.add(row);
                itemsContainer.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }

        itemCountLabel.setText(cart.size() + " items");
        itemsContainer.revalidate();
        itemsContainer.repaint();
    }

    private JButton createButton(String text, Color bgColor, Color hoverColor, boolean isPrimary) {
        JButton button = new JButton(text);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(isPrimary ? Color.WHITE : Color.WHITE);
        button.setBackground(bgColor);
        button.setPreferredSize(new Dimension(isPrimary ? 180 : 120, 40));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(hoverColor);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }
}