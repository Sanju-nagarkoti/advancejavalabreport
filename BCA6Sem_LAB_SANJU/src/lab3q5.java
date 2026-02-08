//create a swing frame to input id and delete the matching records. Do confirmation before deleting.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class lab3q5 extends JFrame implements ActionListener {

    JTextField txtId;
    JButton btnDelete;

    public lab3q5() {
        setTitle("Delete Student");
        setSize(300, 150);
        setLayout(new FlowLayout());

        add(new JLabel("Enter Student ID:"));
        txtId = new JTextField(10);
        add(txtId);

        btnDelete = new JButton("Delete");
        add(btnDelete);
        btnDelete.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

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
                        "jdbc:mysql://localhost:3306/labsem6",
                        "root",
                        ""
                );

                String sql = "DELETE FROM student WHERE id = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, id);

                int result = ps.executeUpdate();

                if (result > 0)
                    JOptionPane.showMessageDialog(this, "Record deleted successfully");
                else
                    JOptionPane.showMessageDialog(this, "No record found");

                con.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.toString());
            }
        }
    }

    public static void main(String[] args) {
        new lab3q5();
    }
}
