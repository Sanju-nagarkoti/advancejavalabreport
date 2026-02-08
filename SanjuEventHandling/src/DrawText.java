import javax.swing.*;
import java.awt.*;
public class DrawText extends JPanel {
    public void paint(Graphics g){
        g.setColor(Color.blue);
        g.setFont(new Font("Algerian", Font.BOLD, 22));
        g.drawString("Tribhuvan University", 20, 20);
    }
    public static void main(String[] args) {
        JFrame jf=new JFrame();
        jf.setSize(500,500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        DrawText ob = new DrawText();
        jf.add(ob);
        jf.setVisible(true);
    }
}
