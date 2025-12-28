
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class StudentFormPage extends Page {

    private Student student;  // passed in and used during edit personnel
    private ArrayList<Person> personnels = new ArrayList<>();

    private JFrame frame = new JFrame("Add Student");

    // basic info inputs
    private JTextField nameInput = new JTextField(getTextFieldColumn());
    private JTextField emailInput = new JTextField(getTextFieldColumn());
    private JTextField phoneNumberInput = new JTextField(getTextFieldColumn());

    // address inputs
    private JTextField unitNumberInput = new JTextField(getTextFieldColumn());
    private JTextField streetInput = new JTextField(getTextFieldColumn());
    private JTextField neighbourhoodInput = new JTextField(getTextFieldColumn());
    private JTextField postcodeInput = new JTextField(getTextFieldColumn());
    private JTextField districtInput = new JTextField(getTextFieldColumn());
    private JComboBox<String> stateInput = new JComboBox<>();

    // additional info inputs
    private JTextField matricNoInput = new JTextField(getTextFieldColumn());
    private JComboBox<String> currentDegreeInput = new JComboBox<>();
    private JComboBox<String> facultyInput = new JComboBox<>();

    public StudentFormPage(ArrayList<Person> personnels) {
        this.personnels = personnels;
    }

    public StudentFormPage(ArrayList<Person> personnels, Student student) {
        this.personnels = personnels;
        this.student = student;
        this.setInputFields();
    }

    public void setInputFields() {
        // insert basic info attributes to input fields (only for textfields)
        nameInput.setText(student.getName());
        emailInput.setText(student.getEmail());
        phoneNumberInput.setText(student.getPhoneNumber());
        // insert address attributes to input fields (only for textfields)
        unitNumberInput.setText(student.getAddress().getUnitNumber());
        streetInput.setText(student.getAddress().getStreet());
        neighbourhoodInput.setText(student.getAddress().getNeighbourhood());
        postcodeInput.setText(Integer.toString(student.getAddress().getPostcode()));
        districtInput.setText(student.getAddress().getDistrict());
        // insert additional info attributes to input fields (only for textfields)
        matricNoInput.setText(student.getMatricNo());
    }

    // show the page to add or edit personnel details
    @Override
    protected void createGui() {
        frame.setLayout(new GridLayout(6, 1));

        if (student != null) {
            frame.setTitle("Edit Student");
        }

        // ---------------------------- basic info ----------------------------
        JPanel basicInfoPanel = new JPanel();
        basicInfoPanel.setLayout(new GridLayout(2, 2));

        // name
        JPanel namePanel = new JPanel();
        JLabel nameLabel = new JLabel("Name: ");
        namePanel.add(nameLabel);
        namePanel.add(nameInput);
        basicInfoPanel.add(namePanel);
        // email
        JPanel emailPanel = new JPanel();
        JLabel emailLabel = new JLabel("Email: ");
        emailPanel.add(emailLabel);
        emailPanel.add(emailInput);
        basicInfoPanel.add(emailPanel);
        // phone number
        JPanel phoneNumberPanel = new JPanel();
        JLabel phoneNumberLabel = new JLabel("Phone Number: ");
        phoneNumberPanel.add(phoneNumberLabel);
        phoneNumberPanel.add(phoneNumberInput);
        basicInfoPanel.add(phoneNumberPanel);

        frame.add(basicInfoPanel);

        // separator line
        JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);
        frame.add(separator);

        // ---------------------------- address section ----------------------------
        JPanel addressPanel = new JPanel();
        addressPanel.setLayout(new GridLayout(3, 2));

        // state
        JPanel statePanel = new JPanel();
        JLabel stateLabel = new JLabel("State");

        for (int i = 0; i < this.getStates().length; i++) {
            stateInput.addItem(this.getStates()[i]);
        }

        // unit number
        JPanel unitNumberPanel = new JPanel();
        JLabel unitNumberLabel = new JLabel("Unit Number: ");
        unitNumberPanel.add(unitNumberLabel);
        unitNumberPanel.add(unitNumberInput);
        addressPanel.add(unitNumberPanel);
        // street
        JPanel streetPanel = new JPanel();
        JLabel streetLabel = new JLabel("Street: ");
        streetPanel.add(streetLabel);
        streetPanel.add(streetInput);
        addressPanel.add(streetPanel);
        // neighbourhood
        JPanel neighbourhoodPanel = new JPanel();
        JLabel neighbourhoodLabel = new JLabel("Neighbourhood: ");
        neighbourhoodPanel.add(neighbourhoodLabel);
        neighbourhoodPanel.add(neighbourhoodInput);
        addressPanel.add(neighbourhoodPanel);
        // postcode
        JPanel postcodePanel = new JPanel();
        JLabel postcodeLabel = new JLabel("Postcode: ");
        postcodePanel.add(postcodeLabel);
        postcodePanel.add(postcodeInput);
        addressPanel.add(postcodePanel);
        // district
        JPanel districtPanel = new JPanel();
        JLabel districtLabel = new JLabel("District: ");
        districtPanel.add(districtLabel);
        districtPanel.add(districtInput);
        addressPanel.add(districtPanel);
        // state
        statePanel.add(stateLabel);
        statePanel.add(stateInput);
        addressPanel.add(statePanel);

        if (student != null) {
            // set the selected state of the student in the combo box if the page is used to edit personnel info
            stateInput.setSelectedItem(student.getAddress().getState());
        }

        frame.add(addressPanel);

        // separator line
        separator = new JSeparator(SwingConstants.HORIZONTAL);
        frame.add(separator);

        // ---------------------------- additional info ----------------------------
        JPanel additionalInfoPanel = new JPanel();
        additionalInfoPanel.setLayout(new GridLayout(2, 2));

        // matric no
        JPanel matricNoPanel = new JPanel();
        JLabel matricNoLabel = new JLabel("Matric No: ");
        matricNoPanel.add(matricNoLabel);
        matricNoPanel.add(matricNoInput);
        additionalInfoPanel.add(matricNoPanel);
        // current degree
        String[] currentDegrees = {"Diploma", "Bachelor", "Master", "PhD"};
        JPanel currentDegreePanel = new JPanel();
        JLabel currentDegreeLabel = new JLabel("Current Degree: ");
        currentDegreePanel.add(currentDegreeLabel);
        currentDegreePanel.add(currentDegreeInput);
        additionalInfoPanel.add(currentDegreePanel);

        for (int i = 0; i < currentDegrees.length; i++) {
            currentDegreeInput.addItem(currentDegrees[i]);
        }

        if (student != null) {
            currentDegreeInput.setSelectedItem(student.getCurrentDegree());
        }

        // faculty
        JPanel facultyPanel = new JPanel();
        JLabel facultyLabel = new JLabel("Faculty: ");
        facultyPanel.add(facultyLabel);
        facultyPanel.add(facultyInput);
        additionalInfoPanel.add(facultyPanel);

        for (int i = 0; i < this.getFaculties().length; i++) {
            facultyInput.addItem(this.getFaculties()[i]);
        }

        if (student != null) {
            // set the selected faclty of the student in the combo box if the page is used to edit personnel info
            facultyInput.setSelectedItem(student.getFaculty());
        }

        frame.add(additionalInfoPanel);

        // ---------------------------- buttons ----------------------------
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add");

        if (student != null) {
            addButton.setText("Save");
        }

        JButton cancelButton = new JButton("Cancel");
        buttonPanel.add(addButton);
        buttonPanel.add(cancelButton);
        addButton.addActionListener(this);
        cancelButton.addActionListener(this);
        frame.add(buttonPanel);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    public boolean validateDigit(String text) {
        for (int i = 0; i < text.length(); i++) {
            char currChar = text.charAt(i);

            if (!Character.isDigit(currChar)) {
                return false;
            }
        }

        return true;
    }

    public boolean validateEmptyField() {
        if (nameInput.getText().isEmpty()
                || emailInput.getText().isEmpty()
                || phoneNumberInput.getText().isEmpty()
                || unitNumberInput.getText().isEmpty()
                || streetInput.getText().isEmpty()
                || neighbourhoodInput.getText().isEmpty()
                || postcodeInput.getText().isEmpty()
                || districtInput.getText().isEmpty()
                || matricNoInput.getText().isEmpty()) {
            return false;
        }

        return true;
    }

    public boolean addPersonnel() {
        // validate if all fields are empty
        if (!validateEmptyField()) {
            JOptionPane.showMessageDialog(null, "Please fill in all fields.", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;  // failed to update personnel
        }

        // validate if postcode is numeric
        if (!validateDigit(postcodeInput.getText())) {
            JOptionPane.showMessageDialog(null, "Please enter only numbers in the postcode field.", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;  // failed to update personnel
        }

        // new address object create from the inputted details
        Address address = new Address(
                unitNumberInput.getText(),
                streetInput.getText(),
                neighbourhoodInput.getText(),
                Integer.parseInt(postcodeInput.getText()),
                districtInput.getText(),
                this.getStates()[stateInput.getSelectedIndex()]
        );

        Student newStudent = new Student(
                matricNoInput.getText(),
                nameInput.getText(),
                emailInput.getText(),
                phoneNumberInput.getText(),
                address,
                (String) currentDegreeInput.getSelectedItem(),
                (String) facultyInput.getSelectedItem()
        );

        personnels.add(newStudent);

        return true;  // successfully updated personnel
    }

    // method to update the personnel info
    public boolean updatePersonnel() {
        // validate if all fields are empty
        if (!validateEmptyField()) {
            JOptionPane.showMessageDialog(null, "Please fill in all fields.", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;  // failed to update personnel
        }

        // validate if postcode is numeric
        if (!validateDigit(postcodeInput.getText())) {
            JOptionPane.showMessageDialog(null, "Please enter only numbers in the postcode field.", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;  // failed to update personnel
        }

        // update basic info
        student.setName(nameInput.getText());
        student.setEmail(emailInput.getText());
        student.setPhoneNumber(phoneNumberInput.getText());
        student.setAddress(unitNumberInput.getText(), streetInput.getText(), neighbourhoodInput.getText(), Integer.parseInt(postcodeInput.getText()), districtInput.getText(), (String) stateInput.getSelectedItem());

        // update additional info
        student.setMatricNo(matricNoInput.getText());
        student.setCurrentDegree((String) currentDegreeInput.getSelectedItem());
        student.setFaculty((String) facultyInput.getSelectedItem());

        return true;  // successfully updated personnel
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Add":
                boolean addStatus = addPersonnel();

                if (addStatus) {
                    frame.dispose();
                }

                break;
            case "Save":
                boolean updateStatus = updatePersonnel();

                if (updateStatus) {
                    frame.dispose();
                }

                break;
            case "Cancel":
                frame.dispose();
                break;
            default:
                break;
        }
    }
}
