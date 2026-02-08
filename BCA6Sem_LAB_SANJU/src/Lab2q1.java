// Create a swing frame with two buttons "Add" and "Multiply" and 3 text fields. Perform addition and multiplication on respective button click. Make 3rd text field read only.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Lab2q1 implements ActionListener {
    JFrame jf;
    JButton b1,b2;
    JTextField t1;
    JTextField t2;
    JTextField t3;
    Lab2q1(){
        jf= new JFrame();
        jf.setSize(400,300);
        jf.setLayout(new FlowLayout());
        jf.setTitle("Sanju");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       
        t1=new JTextField(10);
        jf.add(t1);
        t2 = new JTextField(10);
        jf.add(t2);
        t3 = new JTextField(10);
        jf.add(t3);
        t3.setEditable(false);
        
        b1= new JButton("Add");
        jf.add(b1);
        b1.addActionListener(this);
        b2 = new JButton("Multiply");
        jf.add(b2);
        b2.addActionListener(this);
        
         jf.setVisible(true);
    }
     public static void main(String[] args){
        Lab2q1 ob= new Lab2q1();
    }
    public void actionPerformed(ActionEvent e){
        int a = Integer.parseInt(t1.getText());
        int b= Integer.parseInt(t2.getText());
        int c=0;
        if(e.getSource()==b1)
            c=a+b;
        
        else
            c=a*b;
       
        t3.setText(c + " ");
    }
    
    
}
