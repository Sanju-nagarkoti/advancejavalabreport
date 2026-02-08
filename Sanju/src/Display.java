import java.util.*;
import java.io.*;
public class Display {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a line of text");
        String str=sc.nextLine();
        try{
            FileWriter fw=new FileWriter("tu.txt");
            fw.write(str);
            fw.close();
            FileReader fr=new FileReader("tu.txt");
            int ch;
            while((ch=fr.read())!=-1){
                System.out.print((char)ch);
            }
            fr.close();
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
}
