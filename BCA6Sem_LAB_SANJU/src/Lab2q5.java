//Create a swing frame with a text field and a toggle button. When the toggle button is pressed, it should display "Button is ON" in the text field and when the toggle button is released, it should display "Button is OFF". 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab2q5 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Sanju");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JTextField textField = new JTextField();
        textField.setBounds(50, 40, 250, 30);
        frame.add(textField);

        JToggleButton toggleButton = new JToggleButton("Toggle");
        toggleButton.setBounds(100, 90, 150, 30);
        frame.add(toggleButton);

        toggleButton.addItemListener(e -> {
            if (toggleButton.isSelected()) {
                textField.setText("Button is ON");
            } else {
                textField.setText("Button is OFF");
            }
        });

        frame.setVisible(true);
    }
}
    

