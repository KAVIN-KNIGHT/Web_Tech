package bookstore.ui;

import bookstore.models.User;
import javax.swing.*;
import java.awt.*;

public class UserDashboard extends JFrame {

    public UserDashboard(User user) {
        setTitle("User Dashboard - " + user.getUsername());
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");
        JMenuItem cartItem = new JMenuItem("View Cart");
        JMenuItem ordersItem = new JMenuItem("My Orders");
        JMenuItem logoutItem = new JMenuItem("Logout");
        menu.add(cartItem);
        menu.add(ordersItem);
        menu.addSeparator();
        menu.add(logoutItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        cartItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Open the Book List and add items to cart then use View Cart there."));
        ordersItem.addActionListener(e -> new OrderDetailsFrame(user.getId()).setVisible(true));
        logoutItem.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        // Header with back button
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel welcomeLabel = new JLabel("Welcome, " + user.getUsername() + "!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        welcomeLabel.setHorizontalAlignment(SwingConstants.LEFT);

        JButton backBtn = new JButton("\u2190 Home");
        styleHeaderButton(backBtn);
        backBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });

        header.add(welcomeLabel, BorderLayout.WEST);
        header.add(backBtn, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);
        add(new BookListPanel(user), BorderLayout.CENTER);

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
}
