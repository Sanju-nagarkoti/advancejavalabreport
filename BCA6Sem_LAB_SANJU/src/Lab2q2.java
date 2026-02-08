
/*
Create a swing frame with a menu bar and two menus "File" and "Help". The "File" menu should contain "New","Save","Open" and "Exit" menu items. The "Help" menu should contain "About Us". When "Exit" is clicked, program should terminate. When "About Us" is clicked a custom dialog box should be displayed that prints the "name and contact number of developer" in two different JLabels using font size 26, font style BOLD and font -- Algerian.
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab2q2 extends JFrame implements ActionListener {

    JMenuItem New, save, open, exit, about;

    public Lab2q2() {

        // Create Menu Bar
        JMenuBar menuBar = new JMenuBar();

        // Create Menus
        JMenu fileMenu = new JMenu("File");
        JMenu helpMenu = new JMenu("Help");

        // Create Menu Items
        New = new JMenuItem("New");
        save = new JMenuItem("Save");
        open = new JMenuItem("Open");
        exit = new JMenuItem("Exit");
        about = new JMenuItem("About Us");

        // Add menu items to menus
        fileMenu.add(New);
        fileMenu.add(save);
        fileMenu.add(open);
        fileMenu.addSeparator();
        fileMenu.add(exit);

        helpMenu.add(about);

        // Add menus to menu bar
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        // Set menu bar to frame
        setJMenuBar(menuBar);

        // Add action listeners
        exit.addActionListener(this);
        about.addActionListener(this);

        // Frame settings
        setTitle("Sanju");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Handle menu actions
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == exit) {
            System.exit(0);
        }

        if (e.getSource() == about) {
            showAboutDialog();
        }
    }

    // Custom About Dialog
    private void showAboutDialog() {

        JDialog dialog = new JDialog(this, "About Us", true);
        dialog.setSize(400, 300);
        dialog.setLayout(new GridLayout(2, 1));

        JLabel nameLabel = new JLabel("Developer: Sanju Nagarkoti", JLabel.CENTER);
        JLabel contactLabel = new JLabel("Contact: 98XXXXXXXX", JLabel.CENTER);

        Font font = new Font("Algerian", Font.BOLD, 26);
        nameLabel.setFont(font);
        contactLabel.setFont(font);

        dialog.add(nameLabel);
        dialog.add(contactLabel);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        new Lab2q2();
    }
}