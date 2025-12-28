
public class Staff extends Person {

    private String staffId;
    private double salary;
    private String department;
    private String position;

    public Staff(String name, String email, String phoneNumber, Address address, String staffId, double salary, String department, String position) {
        super(name, email, phoneNumber, address);
        this.staffId = staffId;
        this.salary = salary;
        this.department = department;
        this.position = position;
    }

    @Override
    public String getProfile() {
        return super.getProfile()
                + "Staff Id:" + this.staffId
                + "\nSalary: RM " + String.format("%.2f", salary)
                + "\nDepartmnent: " + this.department
                + "\nPosition: " + this.position
                + "\n";
    }

    public String getStaffId() {
        return this.staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public double getSalary() {
        return this.salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return this.department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return this.position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
