import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class UsingInnerClass {
    JFrame jf;
    JButton b1;
    UsingInnerClass(){
        jf=new JFrame();
        jf.setSize(300,300);
        jf.setLayout(new FlowLayout());
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        b1=new JButton("ok");
        jf.add(b1);
        b1.addActionListener(new HandleEvent());
        jf.setVisible(true);
    }
    public static void main(String[] args){
        UsingInnerClass ob= new UsingInnerClass();
    }
    class HandleEvent implements ActionListener{
        public void actionPerformed(ActionEvent e){
            JOptionPane.showMessageDialog(null, "Hello");
        }
    }
}
