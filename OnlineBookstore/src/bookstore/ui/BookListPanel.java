// BookListPanel.java
package bookstore.ui;

import bookstore.dao.BookDAO;
import bookstore.models.Book;
import bookstore.models.User;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class BookListPanel extends JPanel {
    private final BookDAO bookDAO = new BookDAO();
    private final JTable table;
    private final List<Integer> cart = new ArrayList<>();
    private final User user;

    // Colors
    // Brown-themed palette
    private static final Color PRIMARY_COLOR = new Color(120, 63, 16); // brown
    private static final Color HOVER_COLOR = new Color(210, 180, 140); // light brown hover
    private static final Color SUCCESS_COLOR = new Color(88, 67, 47);
    private static final Color WARNING_COLOR = new Color(153, 101, 21);
    private static final Color BACKGROUND_COLOR = new Color(249, 250, 251);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);

    public BookListPanel(User user) {
        this.user = user;
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create header with search
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Create table with custom renderer
        table = createStyledTable();
        JScrollPane scrollPane = createStyledScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Only show action panel (cart/refresh) for non-admin users
        if (user == null || !"admin".equalsIgnoreCase(user.getRole())) {
            JPanel actionPanel = createActionPanel();
            add(actionPanel, BorderLayout.SOUTH);
        }
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(CARD_COLOR);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(229, 231, 235)),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)));

        JLabel titleLabel = new JLabel("Available Books");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(TEXT_PRIMARY);

        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setBackground(CARD_COLOR);

        JTextField searchField = new JTextField(20);
        styleTextField(searchField);

        JButton searchBtn = new JButton("Search");
        searchBtn.setForeground(Color.BLACK);
        styleButton(searchBtn, PRIMARY_COLOR);

        searchPanel.add(searchField);
        searchPanel.add(searchBtn);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);

        return headerPanel;
    }

    private JTable createStyledTable() {
        List<Book> books = bookDAO.getAllBooks();
        boolean isAdmin = user != null && "admin".equalsIgnoreCase(user.getRole());
        String[] cols;
        Object[][] data;

        if (isAdmin) {
            cols = new String[] { "ID", "Title", "Author", "Price" };
            data = new Object[books.size()][4];
        } else {
            cols = new String[] { "ID", "Title", "Author", "Price", "Actions" };
            data = new Object[books.size()][5];
        }

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            data[i][0] = b.getId();
            data[i][1] = b.getTitle();
            data[i][2] = b.getAuthor();
            data[i][3] = String.format("₹%.2f", b.getPrice());
            if (!isAdmin)
                data[i][4] = "Add to Cart";
        }

        JTable table = new JTable(data, cols);

        // Custom table styling
        table.setRowHeight(50);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        // Make header background subtle and header text black for readability
        table.getTableHeader().setBackground(new Color(245, 247, 250));
        table.getTableHeader().setForeground(Color.BLACK);
        table.getTableHeader().setReorderingAllowed(false);

        // Center align ID and Price
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        // If actions column exists, wire renderer/editor
        if (!isAdmin) {
            int actionCol = table.getColumnCount() - 1;
            table.getColumnModel().getColumn(actionCol).setCellRenderer(new ButtonRenderer());
            table.getColumnModel().getColumn(actionCol).setCellEditor(new ButtonEditor(new JCheckBox(), this));
        }

        // Column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(60);
        table.getColumnModel().getColumn(1).setPreferredWidth(250);
        table.getColumnModel().getColumn(2).setPreferredWidth(200);
        table.getColumnModel().getColumn(3).setPreferredWidth(120);

        return table;
    }

    // Public method to reload table data after external changes (e.g., new book
    // added)
    public void reloadData() {
        List<Book> books = bookDAO.getAllBooks();
        boolean isAdmin = user != null && "admin".equalsIgnoreCase(user.getRole());
        String[] cols;
        Object[][] data;

        if (isAdmin) {
            cols = new String[] { "ID", "Title", "Author", "Price" };
            data = new Object[books.size()][4];
        } else {
            cols = new String[] { "ID", "Title", "Author", "Price", "Actions" };
            data = new Object[books.size()][5];
        }

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            data[i][0] = b.getId();
            data[i][1] = b.getTitle();
            data[i][2] = b.getAuthor();
            data[i][3] = String.format("₹%.2f", b.getPrice());
            if (!isAdmin)
                data[i][4] = "Add to Cart";
        }

        DefaultTableModel model = new DefaultTableModel(data, cols) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // only actions column is editable if present
                return !isAdmin && column == (getColumnCount() - 1);
            }
        };

        table.setModel(model);

        // Reapply styling and renderers/editors
        table.setRowHeight(50);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(245, 247, 250));
        table.getTableHeader().setForeground(Color.BLACK);
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        if (!isAdmin) {
            int actionCol = table.getColumnCount() - 1;
            table.getColumnModel().getColumn(actionCol).setCellRenderer(new ButtonRenderer());
            table.getColumnModel().getColumn(actionCol).setCellEditor(new ButtonEditor(new JCheckBox(), this));
            table.getColumnModel().getColumn(actionCol).setPreferredWidth(120);
        }

        table.getColumnModel().getColumn(0).setPreferredWidth(60);
        table.getColumnModel().getColumn(1).setPreferredWidth(250);
        table.getColumnModel().getColumn(2).setPreferredWidth(200);
        table.getColumnModel().getColumn(3).setPreferredWidth(120);

        revalidate();
        repaint();
    }

    private JScrollPane createStyledScrollPane(JTable table) {
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(229, 231, 235)));
        scrollPane.getViewport().setBackground(Color.WHITE);
        return scrollPane;
    }

    private JPanel createActionPanel() {
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actionPanel.setBackground(BACKGROUND_COLOR);
        actionPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JButton viewCartBtn = createCartButton();
        JButton refreshBtn = createRefreshButton();

        actionPanel.add(refreshBtn);
        actionPanel.add(viewCartBtn);

        return actionPanel;
    }

    private JButton createCartButton() {
        JButton cartBtn = new JButton("View Cart (" + cart.size() + ")");
        cartBtn.setForeground(Color.BLACK);
        styleButton(cartBtn, SUCCESS_COLOR);
        cartBtn.addActionListener(e -> handleViewCart(user));
        return cartBtn;
    }

    private JButton createRefreshButton() {
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.setForeground(Color.BLACK);
        styleButton(refreshBtn, TEXT_SECONDARY);
        refreshBtn.addActionListener(e -> refreshBookList());
        return refreshBtn;
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(209, 213, 219)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        field.setPreferredSize(new Dimension(200, 35));
    }

    private void styleButton(JButton button, Color backgroundColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(backgroundColor);
        // Use black text for better visibility on bright backgrounds
        button.setForeground(Color.BLACK);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(backgroundColor.darker()),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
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

    public void handleAddToCart(int row) {
        if (row == -1) {
            showMessage("Please select a book first!", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int bookId = (Integer) table.getValueAt(row, 0);
        String bookTitle = (String) table.getValueAt(row, 1);

        cart.add(bookId);
        updateCartButton();

        showMessage("<html><b>" + bookTitle + "</b> has been added to your cart!</html>",
                "Book Added", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleViewCart(User user) {
        if (cart.isEmpty()) {
            showMessage("Your cart is empty. Add some books first!", "Empty Cart", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        CartFrame frame = new CartFrame(cart, user);
        frame.setLocationRelativeTo(this);
        frame.setVisible(true);
    }

    private void refreshBookList() {
        // Reinitialize the panel
        removeAll();
        add(new BookListPanel(user));
        revalidate();
        repaint();
        showMessage("Book list refreshed!", "Refresh Complete", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateCartButton() {
        Component[] components = ((JPanel) getComponent(2)).getComponents();
        for (Component comp : components) {
            if (comp instanceof JButton && ((JButton) comp).getText().startsWith("View Cart")) {
                ((JButton) comp).setText("View Cart (" + cart.size() + ")");
                break;
            }
        }
    }

    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }

    // Custom cell renderer for buttons
    private class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
            setFont(new Font("Segoe UI", Font.BOLD, 12));
            setBackground(PRIMARY_COLOR);
            setForeground(Color.BLACK);
            setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        }

        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            setText((value == null) ? "" : value.toString());
            return this;
        }
    }

    // Custom cell editor for buttons
    private class ButtonEditor extends DefaultCellEditor {
        private final JButton button;
        private final BookListPanel panel;
        private int currentRow;

        public ButtonEditor(JCheckBox checkBox, BookListPanel panel) {
            super(checkBox);
            this.panel = panel;
            this.button = new JButton();
            this.button.setOpaque(true);
            this.button.setFont(new Font("Segoe UI", Font.BOLD, 12));
            this.button.setBackground(PRIMARY_COLOR);
            this.button.setForeground(Color.BLACK);
            this.button.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            this.button.setCursor(new Cursor(Cursor.HAND_CURSOR));

            this.button.addActionListener(e -> {
                fireEditingStopped();
                panel.handleAddToCart(currentRow);
            });
        }

        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            currentRow = row;
            button.setText((value == null) ? "" : value.toString());
            return button;
        }

        public Object getCellEditorValue() {
            return "Add to Cart";
        }
    }
}