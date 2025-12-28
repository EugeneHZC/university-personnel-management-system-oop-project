
public class Student extends Person {

    private String matricNo;
    private String currentDegree;  // diploma, bachelor, master, phd
    private String faculty;

    public Student(String matricNo, String name, String email, String phoneNumber, Address address, String currentDegree, String faculty) {
        super(name, email, phoneNumber, address);
        this.matricNo = matricNo;
        this.currentDegree = currentDegree;
        this.faculty = faculty;
    }

    @Override
    public String getProfile() {
        return super.getProfile()
                + "Matric No: " + this.matricNo
                + "\nCurrent Degree: " + this.currentDegree
                + "\nFaculty: " + this.faculty
                + "\n";
    }

    public String getMatricNo() {
        return this.matricNo;
    }

    public void setMatricNo(String matricNo) {
        this.matricNo = matricNo;
    }

    public String getCurrentDegree() {
        return this.currentDegree;
    }

    public void setCurrentDegree(String currentDegree) {
        this.currentDegree = currentDegree;
    }

    public String getFaculty() {
        return this.faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }
}
