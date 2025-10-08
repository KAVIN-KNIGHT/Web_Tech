// AddBookFrame.java
package bookstore.ui;

import bookstore.dao.BookDAO;
import bookstore.models.Book;

import javax.swing.*;
import java.awt.*;

public class AddBookFrame extends JFrame {
    private final BookDAO bookDAO = new BookDAO();
    private final Runnable onSuccess;

    public AddBookFrame() {
        this(null);
    }

    public AddBookFrame(Runnable onSuccess) {
        this.onSuccess = onSuccess;
        setTitle("Add New Book");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Set icon for the frame
        setIconImage(new ImageIcon("book_icon.png").getImage()); // Add your icon file

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(248, 249, 250));

        // Header (with Back button)
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(248, 249, 250));
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel headerLabel = new JLabel("Add New Book");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerLabel.setForeground(new Color(33, 37, 41));
        headerLabel.setHorizontalAlignment(SwingConstants.LEFT);

        JButton backBtn = new JButton("\u2190 Back");
        styleHeaderButton(backBtn);
        backBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });

        header.add(headerLabel, BorderLayout.WEST);
        header.add(backBtn, BorderLayout.EAST);

        // Form panel
        JPanel formPanel = createFormPanel();

        // Button panel
        JPanel buttonPanel = createButtonPanel();

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
        pack();
    }

    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(222, 226, 230)),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JTextField titleField = createStyledTextField();
        JTextField authorField = createStyledTextField();
        JTextField priceField = createStyledTextField();

        JLabel titleLabel = createFormLabel("Book Title:");
        JLabel authorLabel = createFormLabel("Author:");
        JLabel priceLabel = createFormLabel("Price (₹):");

        // Title row
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        formPanel.add(titleLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        formPanel.add(titleField, gbc);

        // Author row
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        formPanel.add(authorLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        formPanel.add(authorField, gbc);

        // Price row
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        formPanel.add(priceLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        formPanel.add(priceField, gbc);

        // Add action listeners
        JButton addBtn = new JButton("Add Book");
        addBtn.setForeground(Color.BLACK);
        styleButton(addBtn, new Color(40, 167, 69));

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 10, 0, 10);
        formPanel.add(addBtn, gbc);

        addBtn.addActionListener(e -> handleAddBook(titleField, authorField, priceField));

        return formPanel;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(206, 212, 218)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        return field;
    }

    private JLabel createFormLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(new Color(73, 80, 87));
        return label;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(new Color(248, 249, 250));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setForeground(Color.BLACK);
        styleButton(cancelBtn, new Color(108, 117, 125));

        cancelBtn.addActionListener(e -> dispose());

        buttonPanel.add(cancelBtn);
        return buttonPanel;
    }

    private void styleButton(JButton button, Color backgroundColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(backgroundColor.darker()),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effects
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor);
            }
        });
    }

    // Header-style button used across frames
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

    private void handleAddBook(JTextField title, JTextField author, JTextField price) {
        String t = title.getText().trim();
        String a = author.getText().trim();
        double pr = 0.0;

        try {
            pr = Double.parseDouble(price.getText().trim());
            if (pr < 0) {
                JOptionPane.showMessageDialog(this,
                        "Price cannot be negative",
                        "Invalid Price",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid price",
                    "Invalid Price",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (t.isEmpty() || a.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Book b = new Book(0, t, a, pr);
        boolean ok = bookDAO.addBook(b);

        if (ok) {
            JOptionPane.showMessageDialog(this,
                    "Book '" + t + "' has been added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            if (onSuccess != null)
                onSuccess.run();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Failed to add book. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}