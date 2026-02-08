import javax.swing.*;
import java.awt.*;
public class Flag extends JPanel {
    public void paint(Graphics g){
        Polygon p = new Polygon();
        p.addPoint(50,50);
        p.addPoint(150,150);
        p.addPoint(50,150);
        p.addPoint(150,250);
        p.addPoint(50,250);
        g.drawPolygon(p);
        g.drawArc(65, 100, 20, 20, 180, 180);
        g.drawArc(65, 200, 20, 20, 0, 360);
    }
    public static void main(String[] args) {
        JFrame jf=new JFrame();
        jf.setSize(500,500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Flag ob = new Flag();
        jf.add(ob);
        jf.setVisible(true);
    }
}

