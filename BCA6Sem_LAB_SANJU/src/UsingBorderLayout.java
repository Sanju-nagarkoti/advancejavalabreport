// WAP to design a frame using BorderLayout.
import javax.swing.*;
import java.awt.*;
public class UsingBorderLayout {
    public static void main(String[] args) {
        JFrame jf = new JFrame();
        jf.setSize(300,300);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(new BorderLayout(10,10));
        JButton b1 = new JButton("One");
        JButton b2 = new JButton("Two");
        JButton b3 = new JButton("Three");
        JButton b4 = new JButton("Four");
        JButton b5 = new JButton("Five");
        jf.add(b1,BorderLayout.NORTH);
        jf.add(b2,BorderLayout.SOUTH);
        jf.add(b3,BorderLayout.WEST);
        jf.add(b4,BorderLayout.EAST);
        jf.add(b5,BorderLayout.CENTER);
        jf.setVisible(true);
    }
    
}
