
public class Member extends Customer
{
    // Attributes
    private String membershipID;
    private double discount = 0.10;

    // Constructor
    public Member(String id, String name, String emailaddress,
                  String phonenumber, String membershipID,
                  double discount) {

        super(id, name, emailaddress, phonenumber);

        this.membershipID = membershipID;
        this.discount = discount;
    }

    // Getter (Accessor)
    public String getMembershipID() {
        return membershipID;
    }

    public double getDiscount() {
        return discount;
    }

    // Setter (Mutator)
    public void setMembershipID(String membershipID) {
        this.membershipID = membershipID;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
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
