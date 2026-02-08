//Create a swing frame where we can provide input for id, name, address, age and on submit button click, the information should be saved to the database.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class lab3q6 extends JFrame implements ActionListener {

    JTextField txtId, txtName, txtAddress, txtAge;
    JButton btnSave;

    public lab3q6() {

        setTitle("Student Entry");
        setSize(350, 250);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("ID"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel("Name"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel("Address"));
        txtAddress = new JTextField();
        add(txtAddress);

        add(new JLabel("Age"));
        txtAge = new JTextField();
        add(txtAge);

        btnSave = new JButton("Save");
        add(btnSave);
        add(new JLabel());

        btnSave.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        int id = Integer.parseInt(txtId.getText());
        String name = txtName.getText();
        String address = txtAddress.getText();
        int age = Integer.parseInt(txtAge.getText());

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/labsem6",
                    "root",
                    ""
            );

            String sql = "INSERT INTO student(id,name,address,age) VALUES (?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, address);
            ps.setInt(4, age);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Record saved successfully");

            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    public static void main(String[] args) {
        new lab3q6();
    }
}

