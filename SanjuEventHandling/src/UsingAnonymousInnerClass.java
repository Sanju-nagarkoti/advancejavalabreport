import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class UsingAnonymousInnerClass {
    JFrame jf;
    JButton b1;
    UsingAnonymousInnerClass(){
        jf=new JFrame();
        jf.setSize(300,300);
        jf.setLayout(new FlowLayout());
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        b1=new JButton("ok");
        jf.add(b1);
        b1.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
              JOptionPane.showMessageDialog(null, " Hello");  
            }
        });
        jf.setVisible(true);
    }
        public static void main(String[] args){
            UsingAnonymousInnerClass ob = new UsingAnonymousInnerClass();
        }
}