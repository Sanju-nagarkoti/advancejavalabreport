import javax.swing.*;
import java.awt.*;
public class DrawLine extends JPanel {
    public void paint(Graphics g){
        g.setColor(Color.red);
        g.fillOval(50,50,100,100);
        g.setColor(Color.blue);
        g.fillRect(150, 150, 300, 200);
    }
    public static void main(String[] args) {
        JFrame jf=new JFrame();
        jf.setSize(500,500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        DrawLine ob = new DrawLine();
        jf.add(ob);
        jf.setVisible(true);
    }
}
