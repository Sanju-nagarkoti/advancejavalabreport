//Create a swing frame with 2 buttons [show,hide] and a text field. When hide button is clicked, text field should hide (disappear) and when show button is clicked, the text field should be visible.

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class  Lab2q7 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Show and Hide");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JTextField textField = new JTextField(15);

        JButton b1 = new JButton("Show");
        JButton b2 = new JButton("Hide");

        frame.add(textField);
        frame.add(b1);
        frame.add(b2);

        b2.addActionListener(e -> textField.setVisible(false));

        b1.addActionListener(e -> textField.setVisible(true));

        frame.setVisible(true);
    }
}