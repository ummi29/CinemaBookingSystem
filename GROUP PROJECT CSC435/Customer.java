
public abstract class Customer
{
    // Attributes
    private String id;
    private String name;
    private String emailaddress;
    private String phonenumber;

    // Constructor
    public Customer(String id, String name, String emailaddress, String phonenumber) {
        this.id = id;
        this.name = name;
        this.emailaddress = emailaddress;
        this.phonenumber = phonenumber;
    }

    // Getter (Accessor)
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmailAddress() {
        return emailaddress;
    }

    public String getPhoneNumber() {
        return phonenumber;
    }

    // Setter (Mutator)
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmailAddress(String emailaddress) {
        this.emailaddress = emailaddress;
    }

    public void setPhoneNumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }
    
    public abstract double getDiscount();
    
    // Abstract Method
    public abstract void displayCustomer();

}
