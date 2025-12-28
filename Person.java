
public class Person {

    private String name;
    private String email;
    private String phoneNumber;
    private Address address;

    public Person(String name, String email, String phoneNumber, Address address) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;

    }

    public String getProfile() {
        return "Name: " + this.name
                + "\nEmail: " + this.email
                + "\nPhone Number: " + this.phoneNumber
                + "\nAddress: " + this.address.getAddress()
                + "\n----------------------------------------\n";
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Address getAddress() {
        return this.address;
    }

    public void setAddress(String unitNumber, String street, String neighbourhood, int postcode, String district, String state) {
        this.address.setAddress(unitNumber, street, neighbourhood, postcode, district, state);
    }

}
