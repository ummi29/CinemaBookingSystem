
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;

public class FoodBeverageBookingGui extends JFrame {

    private ArrayList<FoodNBeverage> menuList;
    private ArrayList<OrderItem> orderList;

    private JPanel menuPanel;
    private JPanel cartPanel;

    private JLabel totalLabel;
    private JTextArea receiptArea;

    private Color darkColor = new Color(35, 35, 45);
    private Color accentColor = new Color(220, 55, 65);
    private Color backgroundColor = new Color(245, 245, 248);

    public FoodBeverageBookingGui() {

        menuList = new ArrayList<>();
        orderList = new ArrayList<>();

        setTitle("Cinema Food & Beverage Booking");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createMenu();
        createGUI();
    }

    // ================= MENU DATA =================

    private void createMenu() {

        menuList.add(new FoodNBeverage(
                "Popcorn", "", "", 8.00,
                "images/popcorn.jpg"));

        menuList.add(new FoodNBeverage(
                "Nachos", "", "", 10.00,
                "images/nachos.jpg"));

        menuList.add(new FoodNBeverage(
                "Hot Dog", "", "", 9.00,
                "images/hotdog.jpg"));

        menuList.add(new FoodNBeverage(
                "", "Coca-Cola", "", 5.00,
                "images/cocacola.jpg"));

        menuList.add(new FoodNBeverage(
                "", "Sprite", "", 5.00,
                "images/sprite.jpg"));

        menuList.add(new FoodNBeverage(
                "", "Mineral Water", "", 3.00,
                "images/water.jpg"));

        menuList.add(new FoodNBeverage(
                "", "", "Popcorn + Coca-Cola", 12.00,
                "images/combo.jpg"));
    }

    // ================= MAIN GUI =================

    private void createGUI() {

        setLayout(new BorderLayout());
        getContentPane().setBackground(backgroundColor);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(darkColor);
        header.setBorder(new EmptyBorder(18, 25, 18, 25));

        JLabel title = new JLabel("CINEMA FOOD & BEVERAGES");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel subtitle = new JLabel("Choose your favourite snacks and drinks");
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setBackground(darkColor);
        headingPanel.add(title);
        headingPanel.add(Box.createVerticalStrut(5));
        headingPanel.add(subtitle);

        header.add(headingPanel, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);

        // MENU
        menuPanel = new JPanel(new GridLayout(0, 3, 15, 15));
        menuPanel.setBackground(backgroundColor);
        menuPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        for (FoodNBeverage item : menuList) {
            menuPanel.add(createMenuCard(item));
        }

        JScrollPane menuScroll = new JScrollPane(menuPanel);
        menuScroll.setBorder(null);
        menuScroll.getVerticalScrollBar().setUnitIncrement(16);

        // MENU SECTION
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(backgroundColor);

        JLabel menuTitle = new JLabel("  OUR MENU");
        menuTitle.setFont(new Font("Arial", Font.BOLD, 18));
        menuTitle.setBorder(new EmptyBorder(12, 5, 5, 5));

        leftPanel.add(menuTitle, BorderLayout.NORTH);
        leftPanel.add(menuScroll, BorderLayout.CENTER);

        // CART SECTION
        JPanel rightPanel = createCartPanel();

        // MAIN CONTENT
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(backgroundColor);
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        mainPanel.add(leftPanel, BorderLayout.CENTER);
        mainPanel.add(rightPanel, BorderLayout.EAST);

        add(mainPanel, BorderLayout.CENTER);
    }

    // ================= MENU CARD =================

    private JPanel createMenuCard(FoodNBeverage item) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);

        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(220, 220, 220)),
                new EmptyBorder(10, 10, 10, 10)));

        // IMAGE
        JLabel imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(180, 125));
        imageLabel.setMaximumSize(new Dimension(180, 125));
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        ImageIcon icon = new ImageIcon(item.getImagePath());

        if (icon.getIconWidth() > 0) {

            Image image = icon.getImage().getScaledInstance(
                    180, 125, Image.SCALE_SMOOTH);

            imageLabel.setIcon(new ImageIcon(image));

        } else {
            imageLabel.setText("Image Not Found");
        }

        // ITEM NAME
        JLabel nameLabel = new JLabel(getItemName(item));
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // PRICE
        JLabel priceLabel = new JLabel(
                "RM " + String.format("%.2f", item.getPrice()));

        priceLabel.setFont(new Font("Arial", Font.BOLD, 15));
        priceLabel.setForeground(accentColor);
        priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // QUANTITY
        JLabel quantityText = new JLabel("Quantity");
        quantityText.setAlignmentX(Component.CENTER_ALIGNMENT);

        JSpinner quantitySpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 50, 1));

        quantitySpinner.setMaximumSize(new Dimension(80, 30));
        quantitySpinner.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ADD BUTTON
        JButton addButton = new JButton("ADD TO CART");
        addButton.setBackground(accentColor);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        addButton.addActionListener(e -> {

            int quantity = (int) quantitySpinner.getValue();

            addToCart(item, quantity);

            quantitySpinner.setValue(1);
        });

        card.add(imageLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(nameLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(priceLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(quantityText);
        card.add(quantitySpinner);
        card.add(Box.createVerticalStrut(10));
        card.add(addButton);

        return card;
    }

    // ================= ITEM NAME =================

    private String getItemName(FoodNBeverage item) {

        if (!item.getFood().isEmpty()) {
            return item.getFood();
        }

        if (!item.getDrink().isEmpty()) {
            return item.getDrink();
        }

        return item.getCombo();
    }

    // ================= CART PANEL =================

    private JPanel createCartPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setPreferredSize(new Dimension(330, 500));
        panel.setBackground(Color.WHITE);

        panel.setBorder(new CompoundBorder(
                new LineBorder(new Color(220, 220, 220)),
                new EmptyBorder(12, 12, 12, 12)));

        JLabel cartTitle = new JLabel("YOUR ORDER");
        cartTitle.setFont(new Font("Arial", Font.BOLD, 19));

        panel.add(cartTitle, BorderLayout.NORTH);

        receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        receiptArea.setText("Your cart is empty.");

        JScrollPane receiptScroll = new JScrollPane(receiptArea);

        panel.add(receiptScroll, BorderLayout.CENTER);

        // BOTTOM
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(Color.WHITE);

        totalLabel = new JLabel("TOTAL: RM 0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton removeButton = new JButton("REMOVE SELECTED ITEM");
        JButton clearButton = new JButton("CLEAR CART");
        JButton checkoutButton = new JButton("CHECKOUT");

        removeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        clearButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        checkoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        removeButton.addActionListener(e -> removeSelectedItem());
        clearButton.addActionListener(e -> clearCart());
        checkoutButton.addActionListener(e -> checkout());

        bottomPanel.add(totalLabel);
        bottomPanel.add(Box.createVerticalStrut(12));
        bottomPanel.add(removeButton);
        bottomPanel.add(Box.createVerticalStrut(7));
        bottomPanel.add(clearButton);
        bottomPanel.add(Box.createVerticalStrut(7));
        bottomPanel.add(checkoutButton);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    // ================= ADD TO CART =================

    private void addToCart(FoodNBeverage item, int quantity) {

        for (OrderItem order : orderList) {

            if (order.item == item) {

                order.quantity += quantity;
                updateCart();
                return;
            }
        }

        orderList.add(new OrderItem(item, quantity));

        updateCart();
    }

    // ================= UPDATE CART =================

    private void updateCart() {

        receiptArea.setText("");

        if (orderList.isEmpty()) {
            receiptArea.setText("Your cart is empty.");
        }

        for (int i = 0; i < orderList.size(); i++) {

            OrderItem order = orderList.get(i);

            double subtotal =
                    order.item.getPrice() * order.quantity;

            receiptArea.append(
                    (i + 1) + ". " + getItemName(order.item) + "\n"
                    + "   Quantity: " + order.quantity + "\n"
                    + "   Price: RM "
                    + String.format("%.2f", order.item.getPrice()) + "\n"
                    + "   Subtotal: RM "
                    + String.format("%.2f", subtotal) + "\n\n");
        }

        totalLabel.setText(
                "TOTAL: RM " + String.format("%.2f", calculateTotal()));
    }

    // ================= REMOVE ITEM =================

    private void removeSelectedItem() {

        if (orderList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty.");
            return;
        }

        String[] options = new String[orderList.size()];

        for (int i = 0; i < orderList.size(); i++) {
            options[i] = getItemName(orderList.get(i).item);
        }

        String selected = (String) JOptionPane.showInputDialog(
                this,
                "Select an item to remove:",
                "Remove Item",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        if (selected != null) {

            for (int i = 0; i < orderList.size(); i++) {

                if (options[i].equals(selected)) {
                    orderList.remove(i);
                    break;
                }
            }

            updateCart();
        }
    }

    // ================= CLEAR CART =================

    private void clearCart() {

        if (orderList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to clear your cart?",
                "Clear Cart",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            orderList.clear();
            updateCart();
        }
    }

    // ================= CALCULATE TOTAL =================

    public double calculateTotal() {

        double total = 0;

        for (OrderItem order : orderList) {
            total += order.item.getPrice() * order.quantity;
        }

        return total;
    }

    // ================= CHECKOUT =================

    private void checkout() {

        if (orderList.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please add items to your cart first.");
            return;
        }

        StringBuilder summary = new StringBuilder();

        summary.append("FOOD & BEVERAGES RECEIPT\n");
        summary.append("============================\n\n");

        for (OrderItem order : orderList) {

            double subtotal =
                    order.item.getPrice() * order.quantity;

            summary.append(getItemName(order.item))
                   .append(" x ")
                   .append(order.quantity)
                   .append(" = RM ")
                   .append(String.format("%.2f", subtotal))
                   .append("\n");
        }

        summary.append("\n============================\n");
        summary.append("TOTAL: RM ")
               .append(String.format("%.2f", calculateTotal()));

        JOptionPane.showMessageDialog(
                this,
                summary.toString(),
                "Checkout Successful",
                JOptionPane.INFORMATION_MESSAGE);

        orderList.clear();
        updateCart();
    }

    // ================= ORDER ITEM CLASS =================

    private class OrderItem {

        private FoodNBeverage item;
        private int quantity;

        public OrderItem(FoodNBeverage item, int quantity) {
            this.item = item;
            this.quantity = quantity;
        }
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            FoodBeverageBooking gui = new FoodBeverageBooking();
            gui.setVisible(true);
        });
    }
}

