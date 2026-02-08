import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Verify implements ActionListener{
    JFrame jf;
    JButton btn,btn1,btn2,btn3;
    JTextField tf,tf1,tf2;
    Verify(){
        jf=new JFrame();
        jf.setSize(400,400);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(new FlowLayout());
        tf=new JTextField(15);
        tf1=new JTextField(15);
        tf2=new JTextField(15);
        btn=new JButton("Add");
        btn1=new JButton("Subtarct");
        btn2=new JButton("Multiply");
        btn3=new JButton("Divide");
        jf.add(tf);
         jf.add(tf1);
          jf.add(tf2);
           jf.add(btn);
            jf.add(btn1);
             jf.add(btn2); 
              jf.add(btn3);
              jf.setVisible(true);
              btn.addActionListener(this);
             btn1.addActionListener(this);
             btn2.addActionListener(this);
             btn3.addActionListener(this);
    }
    public static void main(String[] args) {
        Verify ve=new Verify();
        
    }
    public void actionPerformed(ActionEvent e)
    {
        int num=Integer.parseInt(tf.getText());
         int num1=Integer.parseInt(tf1.getText());
         if(e.getSource()==btn)
         {
             int result=num+num1;
             tf2.setText(result+" ");
         }
         if(e.getSource()==btn1)
         {
             int result=num-num1;
             tf2.setText(result+" ");
         }
         if(e.getSource()==btn2)
         {
             int result=num*num1;
             tf2.setText(result+" ");
             
         }
         if(e.getSource()==btn3)
         {
             int result=num/num1;
             tf2.setText(result+" ");
         }
         
        
    }
    
}
