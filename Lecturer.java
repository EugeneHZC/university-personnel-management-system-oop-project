
public class Lecturer extends Staff {

    private String faculty;

    public Lecturer(String name, String email, String phoneNumber, Address address, String staffID, double salary, String position, String department, String faculty) {
        super(name, email, phoneNumber, address, staffID, salary, department, position);
        this.faculty = faculty;
    }

    @Override
    public String getProfile() {
        return super.getProfile()
                + "Faculty: " + this.faculty;
    }

    public String getFaculty() {
        return this.faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }
}
