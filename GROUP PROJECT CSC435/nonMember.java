public class nonMember extends Customer
{
    // Attributes
    private String membershipID;
    private double discount;

    // Constructor
    public nonMember(String id, String name, String emailaddress,
                     String phonenumber) {

        super(id, name, emailaddress, phonenumber);

        this.membershipID = "N/A";
        this.discount = 0.0;
    }

    // Getter
    public double getDiscount() {
        return discount;
    }

    // Implement Abstract Method
    @Override
    public void displayCustomer() {
        System.out.println("Customer ID: " + getId());
        System.out.println("Customer Name: " + getName());
        System.out.println("Email Address: " + getEmailAddress());
        System.out.println("Phone Number: " + getPhoneNumber());
        System.out.println("Membership ID: " + membershipID);
        System.out.printf("Discount: %.0f%%%n", discount * 100);
    }

    // toString Method
    @Override
    public String toString() {
        return "Membership ID: " + membershipID +
               "\nCustomer ID: " + getId() +
               "\nCustomer Name: " + getName() +
               "\nEmail Address: " + getEmailAddress() +
               "\nPhone Number: " + getPhoneNumber() +
               "\nDiscount: " + String.format("%.0f%%", discount * 100);
    }
}