// AdminDashboard.java
package bookstore.ui;

import bookstore.models.User;
import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {
    private BookListPanel bookListPanel;

    // Color scheme matching other pages
    private static final Color PRIMARY_COLOR = new Color(120, 63, 16);
    private static final Color ACCENT_COLOR = new Color(181, 101, 29);
    private static final Color BACKGROUND_COLOR = new Color(248, 250, 255);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(51, 51, 51);
    private static final Color TEXT_SECONDARY = new Color(102, 102, 102);

    // Font definitions
    private static final Font NAV_FONT = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 14);

    public AdminDashboard(User user) {
        setTitle("Admin Dashboard - Bookstore Management System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Create main content panel with consistent background
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // Create modern header matching BookListFrame
        JPanel headerPanel = createHeaderPanel(user);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Add book list panel and keep reference for refreshes
        this.bookListPanel = new BookListPanel(user);
        mainPanel.add(this.bookListPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private JPanel createHeaderPanel(User user) {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(CARD_COLOR);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(229, 231, 235)),
                BorderFactory.createEmptyBorder(15, 30, 15, 30)));

        // Left side - Title and subtitle
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(CARD_COLOR);

        JLabel titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(TEXT_PRIMARY);

        JLabel subtitleLabel = new JLabel("Manage books and system operations");
        subtitleLabel.setFont(SUBTITLE_FONT);
        subtitleLabel.setForeground(TEXT_SECONDARY);

        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(subtitleLabel, BorderLayout.CENTER);

        // Right side - User info and actions
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        userPanel.setBackground(CARD_COLOR);

        JLabel userLabel = new JLabel("Admin: " + user.getUsername());
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        userLabel.setForeground(PRIMARY_COLOR);

        JButton backBtn = new JButton("Back to Dashboard");
        styleHeaderButton(backBtn);

        JButton addBookBtn = new JButton("Add New Book");
        styleHeaderButton(addBookBtn);

        backBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });

        addBookBtn.addActionListener(e -> {
            AddBookFrame f = new AddBookFrame(() -> {
                SwingUtilities.invokeLater(() -> {
                    if (this.bookListPanel != null)
                        this.bookListPanel.reloadData();
                });
            });
            f.setVisible(true);
        });

        userPanel.add(userLabel);
        userPanel.add(backBtn);
        userPanel.add(addBookBtn);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(userPanel, BorderLayout.EAST);

        return headerPanel;
    }

    private void styleHeaderButton(JButton button) {
        button.setFont(BUTTON_FONT);
        button.setBackground(PRIMARY_COLOR);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(PRIMARY_COLOR.darker()),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(PRIMARY_COLOR.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(PRIMARY_COLOR);
            }
        });
    }
}