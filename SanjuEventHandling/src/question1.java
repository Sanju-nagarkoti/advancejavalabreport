import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class question1 implements ActionListener{
    JFrame jf;
    JButton b1;
    JTextField t1;
    question1(){
        jf=new JFrame();
        jf.setSize(300,300);
        jf.setLayout(new FlowLayout());
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        t1=new JTextField(10);
        jf.add(t1);
        b1=new JButton("check");
        jf.add(b1);
        b1.addActionListener(this);
        jf.setVisible(true);
    }
    public static void main(String[] args){
        question1 ob=new question1();
    }
    public void actionPerformed(ActionEvent e){
        int num=Integer.parseInt(t1.getText());
        if(num%2==0)
            JOptionPane.showMessageDialog(null,"Even");
        else
            JOptionPane.showMessageDialog(null,"Odd");
    }
}
