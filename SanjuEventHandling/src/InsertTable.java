import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class InsertTable implements ActionListener {
    JFrame jf;
    JLabel l1,l2,l3,l4; 
    JTextField t1,t2,t3;
    JComboBox t4;
    JButton b1;
    InsertTable(){
        jf=new JFrame();
        jf.setSize(500,500);
        jf.setLayout(new FlowLayout());
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        l1 = new JLabel("Id");
        jf.add(l1);
        t1= new JTextField(10);
        jf.add(t1);
        l2 = new JLabel("Name");
        jf.add(l2);
        t2= new JTextField(10);
        jf.add(t2);
        l3=new JLabel("Faculty");
        jf.add(l3);
        String[] faculty={"BSCCSIT","BCA","BBA"};
        t4=new JComboBox(faculty);
        jf.add(t4);
        l4=new JLabel("Address");
        jf.add(l4);
        t3=new JTextField(10);
        jf.add(t3);
        b1=new JButton("Save");
        jf.add(b1);
        b1.addActionListener(this);
        jf.setVisible(true);
    }
    public static void main(String[] args) {
        new InsertTable();
    }
    public void actionPerformed(ActionEvent e){
        int id=Integer.parseInt(t1.getText());
        String name=t2.getText();
        String address=t3.getText();
        String faculty=t4.getSelectedItem().toString();
        
        String url = "jdbc:mysql://localhost:3306/bca62082";
        String username="root";
        String password = "";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url,username,password);  
            String query="insert into student(id,name,faculty,address)values(?,?,?,?)";
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, id);
            st.setString(2,name);
            st.setString(3,faculty);
            st.setString(4, address);
            st.execute();
            con.close();
            JOptionPane.showMessageDialog(null, "Record Saved Successfully");
        }catch(Exception ex){
            System.out.println(ex);
        }
    }
    
}
