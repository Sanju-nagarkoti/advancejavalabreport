//Create a swing frame that contains 1 text field for name, 1 drop down list for faculty, 2 radio buttons for gender (Male,Female), 3 check boxes for hobbies("Music","Dance","Sports"), 1 list box for languages known and a submit button. Use absolute layout (null layout).
import javax.swing.*;
import java.awt.*;

public class Lab2q4 {

    public static void main(String[] args) {

        JFrame frame = new JFrame(" Form");
        frame.setSize(450, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel lbName = new JLabel("Name:");
        lbName.setBounds(30, 30, 120, 25);
        frame.add(lbName);

        JTextField txtName = new JTextField();
        txtName.setBounds(160, 30, 200, 25);
        frame.add(txtName);

        JLabel lbFaculty = new JLabel("Faculty:");
        lbFaculty.setBounds(30, 70, 120, 25);
        frame.add(lbFaculty);

        String[] faculty = {"Science", "Management", "Arts", "IT"};
        JComboBox<String> cmbFaculty = new JComboBox<>(faculty);
        cmbFaculty.setBounds(160, 70, 200, 25);
        frame.add(cmbFaculty);

        JLabel lbGender = new JLabel("Gender:");
        lbGender.setBounds(30, 110, 120, 25);
        frame.add(lbGender);

        JRadioButton rbMale = new JRadioButton("Male");
        rbMale.setBounds(160, 110, 80, 25);
        frame.add(rbMale);

        JRadioButton rbFemale = new JRadioButton("Female");
        rbFemale.setBounds(250, 110, 100, 25);
        frame.add(rbFemale);

        ButtonGroup bgGender = new ButtonGroup();
        bgGender.add(rbMale);
        bgGender.add(rbFemale);

        JLabel lbHobbies = new JLabel("Hobbies:");
        lbHobbies.setBounds(30, 150, 120, 25);
        frame.add(lbHobbies);

        JCheckBox cbMusic = new JCheckBox("Music");
        cbMusic.setBounds(160, 150, 80, 25);
        frame.add(cbMusic);

        JCheckBox cbDance = new JCheckBox("Dance");
        cbDance.setBounds(250, 150, 80, 25);
        frame.add(cbDance);

        JCheckBox cbSports = new JCheckBox("Sports");
        cbSports.setBounds(340, 150, 80, 25);
        frame.add(cbSports);

        JLabel lbLanguage = new JLabel("Languages:");
        lbLanguage.setBounds(30, 190, 120, 25);
        frame.add(lbLanguage);

        String[] languages = {"English", "Nepali", "Hindi", "French", "Chinese"};
        JList<String> listLanguage = new JList<>(languages);
        JScrollPane sp = new JScrollPane(listLanguage);
        sp.setBounds(160, 190, 200, 80);
        frame.add(sp);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(160, 290, 100, 30);
        frame.add(btnSubmit);

        frame.setVisible(true);
    }
}