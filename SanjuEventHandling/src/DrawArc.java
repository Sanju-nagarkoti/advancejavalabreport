import javax.swing.*;
import java.awt.*;
public class DrawArc extends JPanel {
    public void paint(Graphics g){
        g.setColor(Color.red);
        g.drawArc(50,50,200,200,0,360);
    }
    public static void main(String[] args) {
        JFrame jf=new JFrame();
        jf.setSize(500,500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        DrawArc ob = new DrawArc();
        jf.add(ob);
        jf.setVisible(true);
    }
}
                               