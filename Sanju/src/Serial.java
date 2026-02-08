import java.io.*;
class Students implements Serializable{
    private String name, faculty;
    private int age;
    public void setDetails(String n, String f, int a)
    {
        name=n;
        faculty=f;
        age=a;
    }
    public void showDetails()
    {
        System.out.println(name+""+faculty+""+age);
    }
}
public class Serial {
    public static void main(String[] args) {
        Students std=new Students();
       std.setDetails("Ram","BCA",18);
       try{
           FileOutputStream fout=new FileOutputStream("student.txt");
           ObjectOutputStream out=new ObjectOutputStream(fout);
           out.writeObject(std);
           out.close();
           fout.close();
           
       }catch(Exception e){
           System.out.println(e);
       }
       try{
           FileInputStream fin=new FileInputStream("student.txt");
          ObjectInputStream oin=new ObjectInputStream(fin);
          Students std1=(Students)oin.readObject();
          std1.showDetails();
          oin.close();
          fin.close();
          
          
       }catch(Exception e){
           System.out.println(e);
       }
              
    }
    
}
