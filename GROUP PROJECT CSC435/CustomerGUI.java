
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CustomerGUI extends JFrame implements ActionListener {

    private static int customerCounter = 1;

    private JLabel lblTitle, lblID, lblName, lblEmail, lblPhone;

    private JTextField txtID, txtName, txtEmail, txtPhone;

    private JButton btnRegister, btnMembership, btnClear;

    private Customer currentCustomer;

    public CustomerGUI() {

        setTitle("Customer Registration");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        lblTitle = new JLabel("CUSTOMER REGISTRATION");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));

        lblID = new JLabel("Customer ID:");
        lblName = new JLabel("Customer Name:");
        lblEmail = new JLabel("Email Address:");
        lblPhone = new JLabel("Phone Number:");

        txtID = new JTextField(generateCustomerID());
        txtID.setEditable(false);

        txtName = new JTextField();
        txtEmail = new JTextField();
        txtPhone = new JTextField();

        btnRegister = new JButton("Register Customer");
        btnMembership = new JButton("Register Membership");
        btnClear = new JButton("Clear");

        btnRegister.addActionListener(this);
        btnMembership.addActionListener(this);
        btnClear.addActionListener(this);

        btnMembership.setEnabled(false);

        panel.add(lblTitle);
        panel.add(new JLabel(""));

        panel.add(lblID);
        panel.add(txtID);

        panel.add(lblName);
        panel.add(txtName);

        panel.add(lblEmail);
        panel.add(txtEmail);

        panel.add(lblPhone);
        panel.add(txtPhone);

        panel.add(btnRegister);
        panel.add(btnClear);

        panel.add(btnMembership);
        panel.add(new JLabel(""));

        add(panel);
        setVisible(true);
    }

    // Generate Customer ID
    private String generateCustomerID() {
        return String.format("C%03d", customerCounter);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Register Customer
        if (e.getSource() == btnRegister) {

            String id = txtID.getText();
            String name = txtName.getText().trim();
            String email = txtEmail.getText().trim();
            String phone = txtPhone.getText().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all customer details."
                );

                return;
            }

            // Create NonMember customer first
            currentCustomer = new nonMember(
                id, name, email, phone
            );

            JOptionPane.showMessageDialog(
                this,
                currentCustomer.toString(),
                "Customer Registration Successful",
                JOptionPane.INFORMATION_MESSAGE
            );

            customerCounter++;

            btnRegister.setEnabled(false);
            btnMembership.setEnabled(true);
        }

        // Open Membership GUI
        if (e.getSource() == btnMembership) {

            if (currentCustomer != null) {

                new MembershipGUI(currentCustomer, member -> {

                    // Change customer from NonMember to Member
                    currentCustomer = member;

                    btnMembership.setEnabled(false);

                    JOptionPane.showMessageDialog(
                        this,
                        "Customer is now a registered member!"
                    );
                });
            }
        }

        // Clear form
        if (e.getSource() == btnClear) {

            txtID.setText(generateCustomerID());
            txtName.setText("");
            txtEmail.setText("");
            txtPhone.setText("");

            currentCustomer = null;

            btnRegister.setEnabled(true);
            btnMembership.setEnabled(false);
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new CustomerGUI();
        });
    }
}
