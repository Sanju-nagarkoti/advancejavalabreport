/**
 create a swing GUI with a textfield, a button and a label. When the button is clicked, find the factorial of the number entered in textfield and print the result in the label.
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Factorial implements ActionListener {

    JFrame jf;
    JTextField tf;
    JButton b1;
    JLabel result;

    Factorial() {
        jf = new JFrame("Factorial");
        jf.setSize(300, 200);
        jf.setLayout(new FlowLayout());
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        tf = new JTextField(10);
        b1 = new JButton("Find Factorial");
        result = new JLabel("Result: ");

        jf.add(tf);
        jf.add(b1);
        jf.add(result);

        b1.addActionListener(this);

        jf.setVisible(true);
    }

    public static void main(String[] args) {
        new Factorial();
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int n = Integer.parseInt(tf.getText());
            int fact = 1;

            for (int i = 1; i <= n; i++) {
                fact *= i;
            }

            result.setText("Result: " + fact);

        } catch (Exception ex) {
            result.setText("Invalid Input!");
        }
    }
}
