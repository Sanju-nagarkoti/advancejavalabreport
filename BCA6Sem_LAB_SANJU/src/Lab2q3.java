//Create a swing frame with two text fields one for name and another for contact number. Perform validation (name should not contain numbers and contact number should not contain alphaets).
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab2q3 implements ActionListener {

    JTextField txtName, txtContact;
    JLabel lblMessage;
    JButton btnCheck;
    JFrame frame;

    public Lab2q3() {

        // Create JFrame
        frame = new JFrame("Sanju");
        frame.setSize(350, 200);
        frame.setLayout(new GridLayout(4, 2, 10, 10));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Components
        frame.add(new JLabel("Name:"));
        txtName = new JTextField();
        frame.add(txtName);

        frame.add(new JLabel("Contact Number:"));
        txtContact = new JTextField();
        frame.add(txtContact);

        btnCheck = new JButton("Validate");
        btnCheck.addActionListener(this);
        frame.add(btnCheck);

        lblMessage = new JLabel("", JLabel.CENTER);
        frame.add(lblMessage);

        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String name = txtName.getText();
        String contact = txtContact.getText();

        if (!name.matches("[a-zA-Z ]+")) {
            lblMessage.setText("Invalid Name");
            lblMessage.setForeground(Color.RED);
        } else if (!contact.matches("\\d+")) {
            lblMessage.setText("Invalid Contact Number");
            lblMessage.setForeground(Color.RED);
        } else {
            lblMessage.setText("Validation Successful");
            lblMessage.setForeground(Color.GREEN);
        }
    }

    public static void main(String[] args) {
        new Lab2q3();
    }
}

