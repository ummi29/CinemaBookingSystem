
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.function.Consumer;

public class MembershipGUI extends JFrame implements ActionListener {

    private JLabel lblTitle, lblCustomerID, lblMembershipID;
    private JLabel lblName, lblEmail, lblPhone, lblDiscount;

    private JTextField txtCustomerID, txtMembershipID;
    private JTextField txtName, txtEmail, txtPhone, txtDiscount;

    private JButton btnRegister, btnClose;

    private Customer customer;
    private Consumer<Member> onRegistered;

    public MembershipGUI(Customer customer,
                         Consumer<Member> onRegistered) {

        this.customer = customer;
        this.onRegistered = onRegistered;

        setTitle("Membership Registration");
        setSize(450, 430);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));
        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        lblTitle = new JLabel("MEMBERSHIP REGISTRATION");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));

        lblCustomerID = new JLabel("Customer ID:");
        lblMembershipID = new JLabel("Membership ID:");
        lblName = new JLabel("Customer Name:");
        lblEmail = new JLabel("Email Address:");
        lblPhone = new JLabel("Phone Number:");
        lblDiscount = new JLabel("Discount:");

        // Automatically receive customer details
        txtCustomerID = new JTextField(customer.getId());
        txtName = new JTextField(customer.getName());
        txtEmail = new JTextField(customer.getEmailAddress());
        txtPhone = new JTextField(customer.getPhoneNumber());

        // Generate membership information
        MembershipRegistration registration =
            new MembershipRegistration(customer.getId());

        txtMembershipID =
            new JTextField(registration.getMembershipID());

        txtDiscount = new JTextField("10%");

        // Make fields non-editable
        txtCustomerID.setEditable(false);
        txtMembershipID.setEditable(false);
        txtName.setEditable(false);
        txtEmail.setEditable(false);
        txtPhone.setEditable(false);
        txtDiscount.setEditable(false);

        btnRegister = new JButton("Register Membership");
        btnClose = new JButton("Close");

        btnRegister.addActionListener(this);
        btnClose.addActionListener(this);

        panel.add(lblTitle);
        panel.add(new JLabel(""));

        panel.add(lblCustomerID);
        panel.add(txtCustomerID);

        panel.add(lblMembershipID);
        panel.add(txtMembershipID);

        panel.add(lblName);
        panel.add(txtName);

        panel.add(lblEmail);
        panel.add(txtEmail);

        panel.add(lblPhone);
        panel.add(txtPhone);

        panel.add(lblDiscount);
        panel.add(txtDiscount);

        panel.add(btnRegister);
        panel.add(btnClose);

        add(panel);
        setVisible(true);

        // Keep the registration object for this form
        this.registration = registration;
    }

    private MembershipRegistration registration;

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnRegister) {

            // Create Member object using existing customer details
            Member member = new Member(
                customer.getId(),
                customer.getName(),
                customer.getEmailAddress(),
                customer.getPhoneNumber(),
                registration.getMembershipID(),
                registration.getDiscount()
            );

            // Update CustomerGUI with the new Member object
            onRegistered.accept(member);

            JOptionPane.showMessageDialog(
                this,
                member.toString(),
                "Membership Registration Successful",
                JOptionPane.INFORMATION_MESSAGE
            );

            btnRegister.setEnabled(false);
        }

        if (e.getSource() == btnClose) {
            dispose();
        }
    }
}
