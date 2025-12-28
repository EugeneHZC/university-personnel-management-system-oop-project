
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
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

public class StaffFormPage extends Page implements ItemListener {

    private Person person;  // passed in and used during edit personnel
    private ArrayList<Person> personnels = new ArrayList<>();

    private JFrame frame = new JFrame("Add Staff");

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
    private JTextField staffIdInput = new JTextField(getTextFieldColumn());
    private JTextField salaryInput = new JTextField(getTextFieldColumn());
    private JComboBox<String> departmentInput = new JComboBox<>();
    private JTextField positionInput = new JTextField(getTextFieldColumn());
    private JComboBox<String> facultyInput = new JComboBox<>();

    private JPanel facultyPanel = new JPanel();

    public StaffFormPage(ArrayList<Person> personnels) {
        this.personnels = personnels;
    }

    public StaffFormPage(ArrayList<Person> personnels, Person person) {
        this.personnels = personnels;
        this.person = person;

        // insert all fields with existing data for editing (only for textfields)
        this.setInputFields();
    }

    public void setInputFields() {
        // insert basic info attributes to input fields (only for textfields)
        nameInput.setText(person.getName());
        emailInput.setText(person.getEmail());
        phoneNumberInput.setText(person.getPhoneNumber());
        // insert address attributes to input fields (only for textfields)
        unitNumberInput.setText(person.getAddress().getUnitNumber());
        streetInput.setText(person.getAddress().getStreet());
        neighbourhoodInput.setText(person.getAddress().getNeighbourhood());
        postcodeInput.setText(Integer.toString(person.getAddress().getPostcode()));
        districtInput.setText(person.getAddress().getDistrict());

        // insert additional info attributes to input fields (only for textfields)
        if (person instanceof Staff staff) {
            staffIdInput.setText(staff.getStaffId());
            salaryInput.setText(String.format("%.2f", staff.getSalary()));
            positionInput.setText(staff.getPosition());
        } else if (person instanceof Lecturer lecturer) {
            staffIdInput.setText(lecturer.getStaffId());
            salaryInput.setText(String.format("%.2f", lecturer.getSalary()));
            positionInput.setText(lecturer.getPosition());
        }
    }

    // show the page to add or edit personnel details
    @Override
    protected void createGui() {
        frame.setLayout(new GridLayout(6, 1));

        if (person != null) {
            frame.setTitle("Edit Staff");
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

        if (person != null) {
            // set the selected state of the person in the combo box if the page is used to edit personnel info
            stateInput.setSelectedItem(person.getAddress().getState());
        }

        frame.add(addressPanel);

        // separator line
        separator = new JSeparator(SwingConstants.HORIZONTAL);
        frame.add(separator);

        // ---------------------------- additional info ----------------------------
        JPanel additionalInfoPanel = new JPanel();
        additionalInfoPanel.setLayout(new GridLayout(3, 2));

        // staff id
        JPanel staffIdPanel = new JPanel();
        JLabel staffIdLabel = new JLabel("Staff ID: ");
        staffIdPanel.add(staffIdLabel);
        staffIdPanel.add(staffIdInput);
        additionalInfoPanel.add(staffIdPanel);
        // salary
        JPanel salaryPanel = new JPanel();
        JLabel salaryLabel = new JLabel("Salary: ");
        salaryPanel.add(salaryLabel);
        salaryPanel.add(salaryInput);
        additionalInfoPanel.add(salaryPanel);
        // department
        JPanel departmentPanel = new JPanel();
        JLabel departmentLabel = new JLabel("Department: ");
        departmentPanel.add(departmentLabel);
        departmentPanel.add(departmentInput);
        departmentInput.addItemListener(this);
        additionalInfoPanel.add(departmentPanel);

        for (int i = 0; i < this.getDepartments().length; i++) {
            departmentInput.addItem(this.getDepartments()[i]);
        }

        if (person != null && person instanceof Staff staff) {
            // set the selected department of the person in the combo box if the page is used to edit personnel info
            departmentInput.setSelectedItem(staff.getDepartment());
        }

        // position
        JPanel positionPanel = new JPanel();
        JLabel positionLabel = new JLabel("Position: ");
        positionPanel.add(positionLabel);
        positionPanel.add(positionInput);
        additionalInfoPanel.add(positionPanel);
        // faculty for lecturers (add to ui only when user chooses faculty department)
        for (int i = 0; i < this.getFaculties().length; i++) {
            facultyInput.addItem(this.getFaculties()[i]);
        }
        JLabel facultyLabel = new JLabel("Faculty: ");
        facultyPanel.add(facultyLabel);
        facultyPanel.add(facultyInput);
        additionalInfoPanel.add(facultyPanel);

        if (person != null && person instanceof Lecturer lecturer) {
            // set the selected faculty of the person in the combo box if the page is used to edit personnel info
            facultyInput.setSelectedItem(lecturer.getFaculty());
        }

        frame.add(additionalInfoPanel);

        // ---------------------------- buttons ----------------------------
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add");

        if (person != null) {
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
                || staffIdInput.getText().isEmpty()
                || salaryInput.getText().isEmpty()
                || positionInput.getText().isEmpty()) {

            // false means there are empty fields
            return false;
        }

        // true means there are no empty fields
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

        // validate if salary is numeric
        if (!validateDigit(salaryInput.getText())) {
            JOptionPane.showMessageDialog(null, "Please enter only numbers in the salary field.", "Warning", JOptionPane.WARNING_MESSAGE);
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

        if (departmentInput.getSelectedIndex() == 0) {
            // create new lecturer if faculty department is selected
            Lecturer newLecturer = new Lecturer(
                    nameInput.getText(),
                    emailInput.getText(),
                    phoneNumberInput.getText(),
                    address,
                    staffIdInput.getText(),
                    Double.parseDouble(salaryInput.getText()),
                    (String) departmentInput.getSelectedItem(),
                    positionInput.getText(),
                    (String) facultyInput.getSelectedItem()
            );

            personnels.add(newLecturer);
        } else {
            // create new staff if options except for faculty department are selected
            Staff newStaff = new Staff(
                    nameInput.getText(),
                    emailInput.getText(),
                    phoneNumberInput.getText(),
                    address,
                    staffIdInput.getText(),
                    Double.parseDouble(salaryInput.getText()),
                    (String) departmentInput.getSelectedItem(),
                    positionInput.getText()
            );

            personnels.add(newStaff);
        }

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

        // validate if salary is numeric
        if (!validateDigit(salaryInput.getText())) {
            JOptionPane.showMessageDialog(null, "Please enter only numbers in the salary field.", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;  // failed to update personnel
        }

        // update basic info since both lecturer and staff extends person
        person.setName(nameInput.getText());
        person.setEmail(emailInput.getText());
        person.setPhoneNumber(phoneNumberInput.getText());
        person.setAddress(unitNumberInput.getText(), streetInput.getText(), neighbourhoodInput.getText(), Integer.parseInt(postcodeInput.getText()), districtInput.getText(), (String) stateInput.getSelectedItem());

        if (person instanceof Staff staff) {  // lecturer is also considered staff because it extends staff
            staff.setStaffId(staffIdInput.getText());
            staff.setSalary(Double.parseDouble(salaryInput.getText()));
            staff.setDepartment((String) departmentInput.getSelectedItem());
            staff.setPosition(positionInput.getText());
        }

        if (person instanceof Lecturer lecturer) {
            lecturer.setFaculty((String) facultyInput.getSelectedItem());
        }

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

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getSource() == departmentInput && e.getStateChange() == ItemEvent.SELECTED) {
            if (departmentInput.getSelectedIndex() == 0) {
                // faculty for lecturers (add to ui only when user chooses faculty department)
                facultyPanel.setVisible(true);
            } else {
                // hide when other departments are chosen
                facultyPanel.setVisible(false);
            }
        }
    }
}
