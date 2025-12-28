
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class PersonnelDetailPage extends Page {

    private Person person;
    private JFrame frame = new JFrame("Personnel Details");

    public PersonnelDetailPage(Person person) {
        this.person = person;
    }

    @Override
    protected void createGui() {
        frame.setLayout(new BorderLayout());

        JPanel displayPanel = new JPanel();
        JTextArea displayArea = new JTextArea(5, 30);
        displayArea.setText(person.getProfile());
        displayPanel.add(displayArea);

        frame.add(displayPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(this);
        buttonPanel.add(closeButton);

        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        frame.dispose();
    }
}
