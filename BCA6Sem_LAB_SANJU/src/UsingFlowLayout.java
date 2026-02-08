//WAP to design a frame using FlowLayout.
import javax.swing.*;
import java.awt.*;
public class UsingFlowLayout {
    public static void main(String[] args) {
        JFrame jf = new JFrame();
        jf.setSize(300,200);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(new FlowLayout());
        JButton b1 = new JButton("One");
        JButton b2 = new JButton("Two");
        JButton b3 = new JButton("Three");
        jf.add(b1);
        jf.add(b2);
        jf.add(b3);
        jf.setVisible(true);
    }
}
