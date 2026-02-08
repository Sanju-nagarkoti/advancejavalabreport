import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class lab3q4 extends JFrame implements ActionListener {

    JTextField txtAge;
    JButton btnShow;
    JTextArea area;

    public lab3q4() {
        setTitle("Student List");
        setSize(350, 300);
        setLayout(new FlowLayout());

        add(new JLabel("Enter Age:"));
        txtAge = new JTextField(10);
        add(txtAge);

        btnShow = new JButton("Show");
        add(btnShow);
        btnShow.addActionListener(this);

        area = new JTextArea(12, 30);
        add(new JScrollPane(area));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        area.setText("");
        int age = Integer.parseInt(txtAge.getText());

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/labsem6",
                    "root",
                    ""
            );

            String sql = "SELECT id,name,address,age FROM student WHERE age > ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, age);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                area.append(
                        rs.getInt(1) + " " +
                        rs.getString(2) + " " +
                        rs.getString(3) + " " +
                        rs.getInt(4) + "\n"
                );
            }

            con.close();
        } catch (Exception ex) {
            area.setText(ex.toString());
        }
    }

    public static void main(String[] args) {
        new lab3q4();
    }
}
