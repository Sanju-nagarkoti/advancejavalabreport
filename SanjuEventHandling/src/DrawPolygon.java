import javax.swing.*;
import java.awt.*;
public class DrawPolygon extends JPanel {
    public void paint(Graphics g){
        Polygon p = new Polygon();
        p.addPoint(50,200);
        p.addPoint(300,200);
        p.addPoint(150,50);
        g.drawPolygon(p);
    }
    public static void main(String[] args) {
        JFrame jf=new JFrame();
        jf.setSize(500,500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        DrawPolygon ob = new DrawPolygon();
        jf.add(ob);
        jf.setVisible(true);
    }
}
