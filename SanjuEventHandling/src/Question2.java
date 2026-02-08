import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Question2 implements ActionListener {
    JFrame jf;
    JButton b1;
    JTextField t1;
    JTextField t2;
    JTextField t3;
    JTextField t4;
    JLabel l1;
    JLabel l2;
    JLabel l3;
    JLabel l4;
    Question2(){
        jf=new JFrame();
        jf.setSize(300,300);
        jf.setLayout(new FlowLayout());
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        l1=new JLabel("Principal");
        jf.add(l1);
         t1=new JTextField(10);
        jf.add(t1);
        l2=new JLabel("Rate");
        jf.add(l2);
         t2=new JTextField(10);
        jf.add(t2);
        l3=new JLabel("Time");
        jf.add(l3);
                t3=new JTextField(10);
        jf.add(t3);
        l4=new JLabel("SI");
        jf.add(l4);
        t4=new JTextField(10);
        jf.add(t4);
        t4.setEditable(false);
        Font f=new Font("Times New Roman",Font.BOLD,20);
        t4.setFont(f);
        b1=new JButton("check");
        jf.add(b1);
        b1.addActionListener(this);
        jf.setVisible(true);
    }
    public static void main(String[] args){
        Question2 ob=new Question2();
    }
    public void actionPerformed(ActionEvent e){
        int p=Integer.parseInt(t1.getText());
        int t=Integer.parseInt(t2.getText());
        int r=Integer.parseInt(t3.getText());
        int SI=(p*t*r)/100;
        t4.setText(SI+ " ");
        
    }
    
}
