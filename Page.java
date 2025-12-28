
import java.awt.event.ActionListener;
import javax.swing.JFrame;

public abstract class Page extends JFrame implements ActionListener {

    private final int textFieldColumn = 20;

    private final String[] states = {
        "Johor",
        "Kedah",
        "Kelantan",
        "Melaka",
        "Negeri Sembilan",
        "Pahang",
        "Penang",
        "Perak",
        "Perlis",
        "Sabah",
        "Sarawak",
        "Selangor",
        "Terengganu",
        "Wilayah Persekutuan"
    };

    private final String[] departments = {
        "Fakulti",
        "Canselori",
        "Perpustakaan Laman Hikmah",
        "Bahagian Pengurusan Akademik",
        "Polis Bantuan"
    };

    private final String[] faculties = {
        "Fakulti Teknologi Maklumat dan Komunikasi",
        "Fakulti Teknologi dan Kejuruteraan Elektronik dan Komputer ",
        "Fakulti Teknologi dan Kejuruteraan Elektrik",
        "Fakulti Teknologi dan Kejuruteraan Mekanikal",
        "Fakulti Teknologi dan Kejuruteraan Industri dan Pembuatan",
        "Fakulti Pengurusan Teknologi dan Teknousahawanan",
        "Fakulti Kepintaran Buatan dan Keselamatan Siber",
        "Pusat Pembelajaran Bahasa"
    };

    public int getTextFieldColumn() {
        return this.textFieldColumn;
    }

    public String[] getStates() {
        return this.states;
    }

    public String[] getDepartments() {
        return this.departments;
    }

    public String[] getFaculties() {
        return this.faculties;
    }

    protected abstract void createGui();
}
