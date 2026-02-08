//import javax.swing.*;
//import javax.swing.table.DefaultTableModel;
//import java.awt.*;
//import java.awt.event.*;
//import java.sql.*;
//
//public class StudentAgeFrame extends JFrame implements ActionListener {
//
//    JLabel lblAge;
//    JTextField txtAge;
//    JButton btnShow;
//    JTable table;
//    DefaultTableModel model;
//
//    public StudentAgeFrame() {
//
//        setTitle("Students Age Filter");
//        setSize(600, 400);
//        setLayout(new BorderLayout());
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//
//        // Top Panel
//        JPanel top = new JPanel();
//        lblAge = new JLabel("Enter Age:");
//        txtAge = new JTextField(10);
//        btnShow = new JButton("Show Students");
//
//        top.add(lblAge);
//        top.add(txtAge);
//        top.add(btnShow);
//
//        add(top, BorderLayout.NORTH);
//
//        // Table
//        model = new DefaultTableModel();
//        model.addColumn("ID");
//        model.addColumn("Name");
//        model.addColumn("Address");
//        model.addColumn("Age");
//
//        table = new JTable(model);
//        add(new JScrollPane(table), BorderLayout.CENTER);
//
//        btnShow.addActionListener(this);
//
//        setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//
//        model.setRowCount(0); // Clear table
//
//        int age = Integer.parseInt(txtAge.getText());
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection(
//                    "jdbc:mysql://localhost:3306/bca62082", "root", "");
//
//            String sql = "SELECT * FROM studentdb WHERE age > ?";
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setInt(1, age);
//
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()) {
//                model.addRow(new Object[]{
//                        rs.getInt("id"),
//                        rs.getString("name"),
//                        rs.getString("address"),
//                        rs.getInt("age")
//                });
//            }
//
//            rs.close();
//            ps.close();
//            con.close();
//
//        } catch (Exception ex) {
//            JOptionPane.showMessageDialog(this, ex.getMessage());
//        }
//    }
//
//    public static void main(String[] args) {
//        new StudentAgeFrame();
//    }
//}
