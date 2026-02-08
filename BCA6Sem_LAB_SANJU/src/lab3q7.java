//Create a login user interface using swing and perform user validation. 

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class lab3q7 {

    public static void main(String[] args) {

        JFrame f = new JFrame("Login");
        f.setSize(300, 180);
        f.setLayout(new GridLayout(3, 2, 10, 10));

        JLabel lblUser = new JLabel("Username:");
        JTextField txtUser = new JTextField();

        JLabel lblPass = new JLabel("Password:");
        JPasswordField txtPass = new JPasswordField();

        JButton btnLogin = new JButton("Login");

        f.add(lblUser);
        f.add(txtUser);
        f.add(lblPass);
        f.add(txtPass);
        f.add(btnLogin);
        f.add(new JLabel());

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String username = txtUser.getText();
                String password = new String(txtPass.getPassword());

                if (username.equals("sanju") && password.equals("sanju")) {
                    JOptionPane.showMessageDialog(f, "Login Successful");
                } else {
                    JOptionPane.showMessageDialog(f, "Invalid Username or Password");
                }
            }
        });

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
