
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class HomePage extends Page implements ListSelectionListener {

    private JTextField searchBar = new JTextField(30);

    private final ArrayList<Person> personnels = new ArrayList<>();
    private ArrayList<Person> filteredPersonnels = new ArrayList<>();  // search results array

    private JList<String> displayList = new JList<>();

    private JButton editPersonnelButton = new JButton("Edit Personnel");
    private JButton viewDetailsButton = new JButton("View Details");
    private JButton deleteButton = new JButton("Delete Personnel");

    @Override
    protected void createGui() {
        JFrame frame = new JFrame("University Personnel Management System");
        frame.setLayout(new BorderLayout());

        // search panel
        JPanel searchPanel = new JPanel();
        JLabel searchLabel = new JLabel("Search");
        JButton searchButton = new JButton("Search");

        searchPanel.add(searchLabel);
        searchPanel.add(searchBar);
        searchPanel.add(searchButton);
        searchButton.addActionListener(this);
        frame.add(searchPanel, BorderLayout.NORTH);

        // display panel
        JPanel displayPanel = new JPanel();
        displayList.setSize(50, 10);
        displayList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        displayList.addListSelectionListener(this);
        JScrollPane scrollPane = new JScrollPane(displayList);
        displayPanel.add(scrollPane);
        frame.add(displayPanel, BorderLayout.CENTER);

        // ---------------------------- add personnel buttons ----------------------------
        JPanel buttonPanel = new JPanel();
        // add new staff / lecturer
        JButton addNewStaffButton = new JButton("Add New Staff");
        addNewStaffButton.addActionListener(this);
        buttonPanel.add(addNewStaffButton);
        // add new student
        JButton addNewStudentButton = new JButton("Add New Student");
        addNewStudentButton.addActionListener(this);
        buttonPanel.add(addNewStudentButton);
        // edit personnel
        editPersonnelButton.setEnabled(false);
        editPersonnelButton.addActionListener(this);
        buttonPanel.add(editPersonnelButton);
        // view details
        viewDetailsButton.setEnabled(false);
        viewDetailsButton.addActionListener(this);
        buttonPanel.add(viewDetailsButton);
        // delete personnel
        deleteButton.setEnabled(false);
        deleteButton.addActionListener(this);
        buttonPanel.add(deleteButton);

        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // load the list of names upon starting the program
        loadDisplay();
    }

    public void deletePersonnel() {
        int selectedPersonnelIndex = displayList.getSelectedIndex();
        Person personToDelete = filteredPersonnels.get(selectedPersonnelIndex);
        filteredPersonnels.remove(selectedPersonnelIndex);
        personnels.remove(personToDelete);
        loadDisplay();
    }

    public void loadDisplay() {
        filteredPersonnels = new ArrayList<>();
        DefaultListModel<String> nameList = new DefaultListModel<>();  // list to store the names of personnel to display
        String searchKey = searchBar.getText().toLowerCase();

        for (int i = 0; i < personnels.size(); i++) {
            String currPersonName = personnels.get(i).getName();
            String id = "";

            if (personnels.get(i) instanceof Staff staff) {
                id = staff.getStaffId();
            } else if (personnels.get(i) instanceof Lecturer lecturer) {
                id = lecturer.getStaffId();
            } else if (personnels.get(i) instanceof Student student) {
                id = student.getMatricNo();
            }

            // search by names and staff id/matric no
            if (currPersonName.toLowerCase().contains(searchKey) || id.toLowerCase().contains(searchKey)) {
                nameList.addElement(currPersonName);
                filteredPersonnels.add(personnels.get(i));
            }
        }

        displayList.setModel(nameList);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Search":
                // do searching on personnel
                // set button enabled back to false by default
                editPersonnelButton.setEnabled(false);
                viewDetailsButton.setEnabled(false);
                deleteButton.setEnabled(false);

                // start searching and load table
                loadDisplay();
                break;

            case "Add New Staff":
                StaffFormPage staffDetailPage = new StaffFormPage(personnels);
                staffDetailPage.createGui();
                break;
            case "Add New Student":
                StudentFormPage studentDetailPage = new StudentFormPage(personnels);
                studentDetailPage.createGui();
                break;
            case "Edit Personnel":
                Person currPerson = filteredPersonnels.get(displayList.getSelectedIndex());

                if (currPerson instanceof Staff staff) {
                    StaffFormPage editStaffPage = new StaffFormPage(personnels, staff);
                    editStaffPage.createGui();
                } else if (currPerson instanceof Lecturer lecturer) {
                    StaffFormPage editLecturerPage = new StaffFormPage(personnels, lecturer);
                    editLecturerPage.createGui();
                } else if (currPerson instanceof Student student) {
                    StudentFormPage editStudentPage = new StudentFormPage(personnels, student);
                    editStudentPage.createGui();
                }
                break;
            case "View Details":
                Person currPersonToView = filteredPersonnels.get(displayList.getSelectedIndex());
                PersonnelDetailPage personnelDetailPage = new PersonnelDetailPage(currPersonToView);
                personnelDetailPage.createGui();
                break;
            case "Delete Personnel":
                deletePersonnel();
                break;
            default:
                break;
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (displayList.getSelectedIndex() >= 0) {
            editPersonnelButton.setEnabled(true);
            viewDetailsButton.setEnabled(true);
            deleteButton.setEnabled(true);
        }
    }
}
