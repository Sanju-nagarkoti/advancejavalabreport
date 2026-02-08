
package JDBC;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddStudentFrame extends JFrame implements ActionListener {

    JLabel lblId, lblName, lblAddress, lblAge;
    JTextField txtId, txtName, txtAddress, txtAge;
    JButton btnSave;

    public AddStudentFrame() {

        setTitle("Add Student");
        setSize(400, 300);
        setLayout(new GridLayout(5, 2, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblId = new JLabel("Student ID:");
        lblName = new JLabel("Name:");
        lblAddress = new JLabel("Address:");
        lblAge = new JLabel("Age:");

        txtId = new JTextField();
        txtName = new JTextField();
        txtAddress = new JTextField();
        txtAge = new JTextField();

        btnSave = new JButton("Submit");

        add(lblId);
        add(txtId);
        add(lblName);
        add(txtName);
        add(lblAddress);
        add(txtAddress);
        add(lblAge);
        add(txtAge);
        add(new JLabel()); // empty cell
        add(btnSave);

        btnSave.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String address = txtAddress.getText();
            int age = Integer.parseInt(txtAge.getText());

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bca62082",
                    "root",
                    ""
            );

            String sql = "INSERT INTO studentdb VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, address);
            ps.setInt(4, age);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Student record saved successfully!");

            ps.close();
            con.close();

            // Clear fields after save
            txtId.setText("");
            txtName.setText("");
            txtAddress.setText("");
            txtAge.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new AddStudentFrame();
    }
}

