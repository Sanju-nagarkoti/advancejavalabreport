//Create a swing frame with a text field, a text area and a button. When the button is clicked the multiplication table of value entered in text field should be displayed in the text area. 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab2q6 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Multiplication Table[sanju]");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JLabel lblNumber = new JLabel("Enter Number:");
        JTextField txtNumber = new JTextField(10);

        JTextArea textArea = new JTextArea(12, 30);
        JScrollPane scrollPane = new JScrollPane(textArea);

        JButton btnGenerate = new JButton("Show Table");

        frame.add(lblNumber);
        frame.add(txtNumber);
        frame.add(scrollPane);
        frame.add(btnGenerate);

        btnGenerate.addActionListener(e -> {
            textArea.setText("");
            try {
                int num = Integer.parseInt(txtNumber.getText());
                for (int i = 1; i <= 10; i++) {
                    textArea.append(num + " x " + i + " = " + (num * i) + "\n");
                }
            } catch (NumberFormatException ex) {
                textArea.setText("Please enter a valid number");
            }
        });

        frame.setVisible(true);
    }
}