
public class MembershipRegistration {

    private static int membershipCounter = 1;

    private String membershipID;
    private String customerID;
    private double discount;

    public MembershipRegistration(String customerID) {
        this.membershipID = String.format("M%03d", membershipCounter++);
        this.customerID = customerID;
        this.discount = 0.10;
    }

    public String getMembershipID() {
        return membershipID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public double getDiscount() {
        return discount;
    }

    @Override
    public String toString() {
        return "Membership ID: " + membershipID +
               "\nCustomer ID: " + customerID +
               "\nDiscount: " + String.format("%.0f%%", discount * 100);
    }
}
