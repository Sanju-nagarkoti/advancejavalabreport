import javax.swing.*;
import java.awt.*;
public class Draw extends JPanel {
    public void paint(Graphics g){
        g.setColor(Color.black);
        g.fillRect(50, 50, 200, 100);
        g.setColor(Color.red);
        g.setFont(new Font("Algerian", Font.BOLD, 22));
        g.drawString("BCA-TU", 125, 100);
        
    }
    public static void main(String[] args) {
        JFrame jf=new JFrame();
        jf.setSize(500,500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Draw ob = new Draw();
        jf.add(ob);
        jf.setVisible(true);
    }
}
