
public class Address {

    private String unitNumber;
    private String street;
    private String neighbourhood;
    private int postcode;
    private String district;
    private String state;

    public Address(String unitNumber, String street, String neighbourhood, int postcode, String district, String state) {
        this.unitNumber = unitNumber;
        this.street = street;
        this.neighbourhood = neighbourhood;
        this.postcode = postcode;
        this.district = district;
        this.state = state;
    }

    public String getUnitNumber() {
        return this.unitNumber;
    }

    public String getStreet() {
        return this.street;
    }

    public String getNeighbourhood() {
        return this.neighbourhood;
    }

    public int getPostcode() {
        return this.postcode;
    }

    public String getDistrict() {
        return this.district;
    }

    public String getState() {
        return this.state;
    }

    public String getAddress() {
        return this.unitNumber + ", " + this.street + ", " + this.neighbourhood + ", " + this.postcode + ", " + this.district + ", " + this.state;
    }

    public void setAddress(String unitNumber, String street, String neighbourhood, int postcode, String district, String state) {
        this.unitNumber = unitNumber;
        this.street = street;
        this.neighbourhood = neighbourhood;
        this.postcode = postcode;
        this.district = district;
        this.state = state;
    }
}
