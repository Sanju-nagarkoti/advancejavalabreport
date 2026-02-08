import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class SwingGUI {
    public static void main(String[] args) {
        JFrame jf= new JFrame("Swing GUI");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setSize(300,150);
        jf.setLayout(null);
        JTextField tf=new JTextField();
        tf.setBounds(50, 30, 200, 30);
        JButton btn=new JButton("click me");
        btn.setBounds(100,70,100,30);
        btn.addActionListener (new ActionListener(){
            public void actionPerformed(ActionEvent e){
                JOptionPane.showMessageDialog(jf,"you clicked the button");
            }
        
        });
        jf.add(tf);
        jf.add(btn);
        jf.setVisible(true);
        
        
    }
    
}
