import javax.swing.*;
import java.awt.*;

public class UsingGroupLayout extends JFrame {

    public UsingGroupLayout() {
        setTitle("GroupLayout Demo");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create components
        JLabel lblName = new JLabel("Name:");
        JTextField txtName = new JTextField(15);
        JButton btnSubmit = new JButton("Submit");

        // Create panel
        JPanel panel = new JPanel();
        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);

        // Enable gaps
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        // Horizontal grouping
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addComponent(lblName)
                .addComponent(txtName)
                .addComponent(btnSubmit)
        );

        // Vertical grouping
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                .addComponent(lblName)
                .addComponent(txtName)
                .addComponent(btnSubmit)
        );

        add(panel);
        setLocationRelativeTo(null); // Center the frame
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new UsingGroupLayout().setVisible(true);
        });
    }
}
