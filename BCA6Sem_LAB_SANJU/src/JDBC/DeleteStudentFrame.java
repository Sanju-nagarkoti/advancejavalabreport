package JDBC;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteStudentFrame extends JFrame implements ActionListener {

    JLabel lblId;
    JTextField txtId;
    JButton btnDelete;

    public DeleteStudentFrame() {

        setTitle("Delete Student Record");
        setSize(400, 200);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblId = new JLabel("Enter Student ID:");
        txtId = new JTextField(10);
        btnDelete = new JButton("Delete");

        add(lblId);
        add(txtId);
        add(btnDelete);

        btnDelete.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        int id = Integer.parseInt(txtId.getText());

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this record?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/bca62082",
                        "root",
                        ""
                );

                String sql = "DELETE FROM studentdb WHERE id = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(this,
                            "Record deleted successfully!");
                } else {
                    JOptionPane.showMessageDialog(this,
                            "No record found with given ID.");
                } 

                ps.close();
                con.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new DeleteStudentFrame();
    }
}
