
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class FoodBeverageBooking extends JFrame {

    private ArrayList<FoodNBeverage> menuList;
    private ArrayList<OrderItem> orderList;

    private JPanel menuPanel;
    private JTextArea orderArea;
    private JLabel totalLabel;

    public FoodBeverageBooking() {

        menuList = new ArrayList<>();
        orderList = new ArrayList<>();

        setTitle("Cinema Food & Beverage Booking");
        setSize(1000, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createMenu();
        createGUI();
    }

    // Create food, drink and combo menu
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

    // Create GUI
    private void createGUI() {

        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
                "FOOD & BEVERAGES MENU",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10));

        add(heading, BorderLayout.NORTH);

        // Menu panel
        menuPanel = new JPanel(new GridLayout(0, 3, 15, 15));
        menuPanel.setBackground(Color.WHITE);

        menuPanel.setBorder(
                BorderFactory.createTitledBorder("Available Menu"));

        for (FoodNBeverage item : menuList) {
            menuPanel.add(createMenuCard(item));
        }

        JScrollPane menuScroll = new JScrollPane(menuPanel);

        // Order panel
        JPanel orderPanel = createOrderPanel();

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 10, 10, 10));

        centerPanel.add(menuScroll, BorderLayout.CENTER);
        centerPanel.add(orderPanel, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);
    }

    // Create individual menu card
    private JPanel createMenuCard(FoodNBeverage item) {

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // Display image
        JLabel imageLabel = new JLabel();
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        imageLabel.setPreferredSize(new Dimension(150, 110));
        imageLabel.setMaximumSize(new Dimension(150, 110));

        ImageIcon icon = new ImageIcon(item.getImagePath());

        if (icon.getIconWidth() > 0) {

            Image image = icon.getImage().getScaledInstance(
                    150, 110, Image.SCALE_SMOOTH);

            imageLabel.setIcon(new ImageIcon(image));

        } else {
            imageLabel.setText("Image Not Found");
        }

        // Display item name
        JLabel nameLabel = new JLabel(getItemName(item));

        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Display price
        JLabel priceLabel = new JLabel(
                "RM " + String.format("%.2f", item.getPrice()));

        priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Quantity selector
        JSpinner quantitySpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 50, 1));

        quantitySpinner.setMaximumSize(new Dimension(70, 30));
        quantitySpinner.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add button
        JButton addButton = new JButton("Add to Order");

        addButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        addButton.addActionListener(e -> {

            int quantity = (int) quantitySpinner.getValue();

            addToOrder(item, quantity);

            quantitySpinner.setValue(1);
        });

        card.add(Box.createVerticalStrut(10));
        card.add(imageLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(nameLabel);
        card.add(priceLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(quantitySpinner);
        card.add(Box.createVerticalStrut(5));
        card.add(addButton);
        card.add(Box.createVerticalStrut(10));

        return card;
    }

    // Get the name of food, drink or combo
    private String getItemName(FoodNBeverage item) {

        if (!item.getFood().isEmpty()) {
            return item.getFood();
        }

        if (!item.getDrink().isEmpty()) {
            return item.getDrink();
        }

        return item.getCombo();
    }

    // Add item to order
    private void addToOrder(FoodNBeverage item, int quantity) {

        boolean found = false;

        for (OrderItem order : orderList) {

            if (order.item == item) {

                order.quantity += quantity;
                found = true;
                break;
            }
        }

        if (!found) {
            orderList.add(new OrderItem(item, quantity));
        }

        updateOrder();

        JOptionPane.showMessageDialog(
                this,
                getItemName(item) + " added to your order!");
    }

    // Create order summary panel
    private JPanel createOrderPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBorder(
                BorderFactory.createTitledBorder("Your Order"));

        orderArea = new JTextArea(6, 40);
        orderArea.setEditable(false);
        orderArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(orderArea);

        panel.add(scrollPane, BorderLayout.CENTER);

        // Bottom section
        JPanel bottomPanel = new JPanel(new BorderLayout());

        totalLabel = new JLabel("Total: RM 0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));

        bottomPanel.add(totalLabel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel();

        JButton removeButton = new JButton("Remove Last Item");
        JButton clearButton = new JButton("Clear Order");
        JButton checkoutButton = new JButton("Checkout");

        removeButton.addActionListener(e -> removeLastItem());
        clearButton.addActionListener(e -> clearOrder());
        checkoutButton.addActionListener(e -> checkout());

        buttonPanel.add(removeButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(checkoutButton);

        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        panel.setPreferredSize(new Dimension(900, 230));

        return panel;
    }

    // Update order summary
    private void updateOrder() {

        orderArea.setText("");

        for (OrderItem order : orderList) {

            double subtotal =
                    order.item.getPrice() * order.quantity;

            orderArea.append(
                    getItemName(order.item)
                    + " x " + order.quantity
                    + " = RM "
                    + String.format("%.2f", subtotal)
                    + "\n");
        }

        totalLabel.setText(
                "Total: RM " + String.format("%.2f", calculateTotal()));
    }

    // Remove the last item
    private void removeLastItem() {

        if (orderList.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Your order is empty.");

            return;
        }

        orderList.remove(orderList.size() - 1);

        updateOrder();
    }

    // Clear all items
    private void clearOrder() {

        if (orderList.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Your order is already empty.");

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to clear your order?",
                "Clear Order",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {

            orderList.clear();

            updateOrder();
        }
    }

    // Calculate total price
    public double calculateTotal() {

        double total = 0;

        for (OrderItem order : orderList) {

            total += order.item.getPrice() * order.quantity;
        }

        return total;
    }

    // Checkout
    private void checkout() {

        if (orderList.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please add items before checkout.");

            return;
        }

        StringBuilder receipt = new StringBuilder();

        receipt.append("FOOD & BEVERAGES RECEIPT\n");
        receipt.append("----------------------------\n");

        for (OrderItem order : orderList) {

            double subtotal =
                    order.item.getPrice() * order.quantity;

            receipt.append(getItemName(order.item))
                   .append(" x ")
                   .append(order.quantity)
                   .append(" = RM ")
                   .append(String.format("%.2f", subtotal))
                   .append("\n");
        }

        receipt.append("----------------------------\n");
        receipt.append("TOTAL: RM ")
               .append(String.format("%.2f", calculateTotal()));

        JOptionPane.showMessageDialog(
                this,
                receipt.toString(),
                "Checkout",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Inner class to store ordered item and quantity
    private class OrderItem {

        private FoodNBeverage item;
        private int quantity;

        public OrderItem(FoodNBeverage item, int quantity) {

            this.item = item;
            this.quantity = quantity;
        }
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            FoodBeverageBooking window =
                    new FoodBeverageBooking();

            window.setVisible(true);
        });
    }
}
