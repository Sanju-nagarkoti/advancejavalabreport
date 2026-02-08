import javax.swing.*;
public class Test {
    public static void main(String[] args) {
        String name=JOptionPane.showInputDialog(null,"Enter your name: ");
        JOptionPane.showMessageDialog(null,"Your name is: "+name);
        int choice=JOptionPane.showConfirmDialog(null,"Are you sure?");
        if(choice==0){  //if clicked on Yes
            //implementation code here
        }
    }
}
