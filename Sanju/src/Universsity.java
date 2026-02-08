import java.io.*;
public class Universsity {
    public static void main(String[] args) {
        try{
            FileOutputStream fos=new FileOutputStream("college.txt");
            FileInputStream fin=new FileInputStream("university.txt");
            int ch;
            while((ch=fin.read())!=1)
            {
             fos.write(ch);
            }
            fin.close();
            fos.close();
        }catch(Exception e)
        {
            System.out.println(e);
        }
    }
    
}
