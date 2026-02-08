/*
Create a menu driven program with a menu(Application) and a menu item(Exit). When exitt is clicked, terminate the program. Also create shortcut key crel+E for Exit.
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Shortcut implements ActionListener {

    JFrame jf;
    JMenuBar mb;
    JMenu menu;
    JMenuItem exit;

    Shortcut() {

        jf = new JFrame("Menu Example");
        jf.setSize(400, 300);
        jf.setLayout(new FlowLayout());
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ---- Menu Bar ----
        mb = new JMenuBar();
        menu = new JMenu("Application");

        // ---- Menu Item ----
        exit = new JMenuItem("Exit");

        // ---- Shortcut Key: Ctrl + E ----
        exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E, ActionEvent.CTRL_MASK));

        // Add menu item to menu
        menu.add(exit);

        // Add menu to menu bar
        mb.add(menu);

        // Add menu bar to frame
        jf.setJMenuBar(mb);

        // Action Listener
        exit.addActionListener(this);

        jf.setVisible(true);
    }

    public static void main(String[] args) {
        new Shortcut();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == exit) {
            System.exit(0);  // terminate program
        }
    }
}

