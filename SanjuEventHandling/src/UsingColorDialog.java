import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class UsingColorDialog implements ActionListener {
     JFrame jf;
     JButton b1;
     UsingColorDialog() {
        jf=new JFrame();
        jf.setSize(400,400);
        jf.setLayout(new FlowLayout());
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        b1=new JButton("Choose Color");
        jf.add(b1);
        b1.addActionListener(this);
        jf.setVisible(true);
     }
     public static void main(String[] args) {
	new UsingColorDialog();
     }
     public void actionPerformed(ActionEvent e) {
          Color c=JColorChooser.showDialog(null, "Choose a color", Color.yellow);
          jf.getContentPane().setBackground(c);
     }
 }
