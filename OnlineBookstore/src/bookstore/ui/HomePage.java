// HomePage.java
package bookstore.ui;

import bookstore.Session;
import bookstore.models.User;
import javax.swing.*;
import java.awt.*;

public class HomePage extends JFrame {
    private final JLabel statusLabel = new JLabel("Not logged in");
    private JButton loginButton, logoutButton, adminButton;

    private static final Color PRIMARY_COLOR = new Color(120, 63, 16);
    private static final Color ACCENT_COLOR = new Color(181, 101, 29);
    private static final Color HOVER_COLOR = new Color(210, 180, 140);
    private static final Color BACKGROUND_COLOR = new Color(248, 250, 255);
    private static final Color CARD_COLOR = new Color(255, 255, 255);
    private static final Color TEXT_PRIMARY = new Color(51, 51, 51);
    private static final Color TEXT_SECONDARY = new Color(102, 102, 102);

    // Font definitions
    private static final Font NAV_FONT = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font STATUS_FONT = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font HERO_TITLE_FONT = new Font("Segoe UI", Font.BOLD, 36);
    private static final Font HERO_SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 18);
    private static final Font FEATURE_TITLE_FONT = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FEATURE_DESC_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    public HomePage() {
        setTitle("Online Bookstore - Your Literary Journey");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setJMenuBar(createMenuBar());
        showHome();
        refreshStatus();
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(PRIMARY_COLOR);
        menuBar.setPreferredSize(new Dimension(0, 60));

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        navPanel.setOpaque(false);

        navPanel.add(createNavButton("Home", e -> showHome()));
        navPanel.add(createNavButton("Books", e -> openBooks()));
        navPanel.add(createNavButton("Orders", e -> openOrders()));

        adminButton = createNavButton("Admin", e -> openAdmin());
        adminButton.setVisible(false);
        navPanel.add(adminButton);

        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        userPanel.setOpaque(false);

        statusLabel.setForeground(Color.WHITE);
        statusLabel.setFont(STATUS_FONT);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        loginButton = createAuthButton("Login", e -> openLogin(), false);
        logoutButton = createAuthButton("Logout", e -> doLogout(), true);

        userPanel.add(statusLabel);
        userPanel.add(loginButton);
        userPanel.add(logoutButton);

        menuBar.add(Box.createRigidArea(new Dimension(20, 0)));
        menuBar.add(navPanel);
        menuBar.add(Box.createHorizontalGlue());
        menuBar.add(userPanel);
        menuBar.add(Box.createRigidArea(new Dimension(20, 0)));

        return menuBar;
    }

    private JButton createNavButton(String text, java.awt.event.ActionListener action) {
        JButton btn = new JButton(text);
        btn.setForeground(Color.WHITE);
        btn.setFont(NAV_FONT);
        btn.setBackground(PRIMARY_COLOR);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(HOVER_COLOR);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(PRIMARY_COLOR);
            }
        });

        btn.addActionListener(action);
        return btn;
    }

    private JButton createAuthButton(String text, java.awt.event.ActionListener action, boolean isLogout) {
        JButton btn = new JButton(text);
        btn.setFont(BUTTON_FONT);
        btn.setForeground(isLogout ? PRIMARY_COLOR : Color.WHITE);
        btn.setBackground(isLogout ? Color.WHITE : ACCENT_COLOR);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (isLogout) {
                    btn.setBackground(HOVER_COLOR);
                    btn.setForeground(Color.WHITE);
                } else {
                    btn.setBackground(HOVER_COLOR);
                }
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (isLogout) {
                    btn.setBackground(Color.WHITE);
                    btn.setForeground(PRIMARY_COLOR);
                } else {
                    btn.setBackground(ACCENT_COLOR);
                }
            }
        });

        btn.addActionListener(action);
        return btn;
    }

    private void showHome() {
        getContentPane().removeAll();

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);

        // Hero section
        JPanel heroPanel = new JPanel(new GridBagLayout());
        heroPanel.setBackground(BACKGROUND_COLOR);
        heroPanel.setBorder(BorderFactory.createEmptyBorder(100, 60, 80, 60));

        JPanel heroCard = new JPanel();
        heroCard.setLayout(new BoxLayout(heroCard, BoxLayout.Y_AXIS));
        heroCard.setBackground(CARD_COLOR);
        heroCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(50, 50, 50, 50)));
        heroCard.setPreferredSize(new Dimension(600, 350));

        JLabel welcomeLabel = new JLabel("Welcome to BookStore");
        welcomeLabel.setFont(HERO_TITLE_FONT);
        welcomeLabel.setForeground(TEXT_PRIMARY);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Discover your next favorite book in our extensive collection");
        subtitleLabel.setFont(HERO_SUBTITLE_FONT);
        subtitleLabel.setForeground(TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 40, 0));

        JButton exploreBtn = new JButton("Explore Our Collection");
        exploreBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        exploreBtn.setBackground(ACCENT_COLOR);
        exploreBtn.setForeground(Color.WHITE);
        exploreBtn.setBorderPainted(false);
        exploreBtn.setFocusPainted(false);
        exploreBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        exploreBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        exploreBtn.setPreferredSize(new Dimension(250, 50));
        exploreBtn.setMaximumSize(new Dimension(250, 50));
        exploreBtn.addActionListener(e -> openBooks());

        exploreBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                exploreBtn.setBackground(HOVER_COLOR);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                exploreBtn.setBackground(ACCENT_COLOR);
            }
        });

        heroCard.add(welcomeLabel);
        heroCard.add(subtitleLabel);
        heroCard.add(exploreBtn);
        heroPanel.add(heroCard);

        // Features section
        JPanel featuresPanel = new JPanel(new GridLayout(1, 3, 25, 25));
        featuresPanel.setBackground(BACKGROUND_COLOR);
        featuresPanel.setBorder(BorderFactory.createEmptyBorder(0, 40, 60, 40));

        featuresPanel.add(createFeatureCard("📚 Curated Collection",
                "Thousands of hand-picked books across all genres from bestselling authors"));
        featuresPanel.add(createFeatureCard("⚡ Lightning Fast",
                "Same-day delivery in major cities with real-time order tracking"));
        featuresPanel.add(createFeatureCard("🔒 Secure & Safe",
                "Bank-level encryption and 100% secure payment processing"));

        mainPanel.add(heroPanel, BorderLayout.CENTER);
        mainPanel.add(featuresPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
        revalidate();
        repaint();
    }

    private JPanel createFeatureCard(String title, String description) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                BorderFactory.createEmptyBorder(30, 25, 30, 25)));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FEATURE_TITLE_FONT);
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descLabel = new JLabel("<html><center>" + description + "</center></html>");
        descLabel.setFont(FEATURE_DESC_FONT);
        descLabel.setForeground(TEXT_SECONDARY);
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        descLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        card.add(titleLabel);
        card.add(descLabel);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBackground(HOVER_COLOR);
                card.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBackground(CARD_COLOR);
            }
        });

        return card;
    }

    private void openBooks() {
        User u = Session.getCurrentUser();
        BookListFrame f = new BookListFrame(u);
        f.setLocationRelativeTo(this);
        f.setVisible(true);
    }

    private void openOrders() {
        User u = Session.getCurrentUser();
        if (u == null) {
            JOptionPane.showMessageDialog(this, "Please login to view your orders.");
            return;
        }
        new OrderDetailsFrame(u.getId()).setVisible(true);
    }

    private void openAdmin() {
        User u = Session.getCurrentUser();
        if (u == null || !"admin".equalsIgnoreCase(u.getRole())) {
            JOptionPane.showMessageDialog(this, "Admin access only.");
            return;
        }
        new AdminDashboard(u).setVisible(true);
    }

    private void openLogin() {
        new LoginFrame().setVisible(true);
        dispose();
    }

    private void doLogout() {
        Session.clear();
        refreshStatus();
        showHome();
    }

    public void refreshStatus() {
        User u = Session.getCurrentUser();
        if (u == null) {
            statusLabel.setText("Not logged in");
            loginButton.setVisible(true);
            logoutButton.setVisible(false);
            adminButton.setVisible(false);
        } else {
            statusLabel.setText("👤 " + u.getUsername());
            loginButton.setVisible(false);
            logoutButton.setVisible(true);
            adminButton.setVisible("admin".equalsIgnoreCase(u.getRole()));
        }
    }
}