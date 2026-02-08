
import java.util.*;
public class MenuDriven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("1.Add\n2.Subtract\n3.Multiply\n4.Divide");
        System.out.println("Enter two numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("enter your choice");
        int ch = sc.nextInt();
        switch(ch)
        {
            case 1: int sum= a+b;
                    System.out.println("Sum= "+sum );
                    break;
        case 2: int diff= a-b;
                    System.out.println("Difference= "+ diff );
                    break;
       case 3: int pro=a*b;
                System.out.println("Product= "+pro);
                break;
       case 4: int div=a/b;
               System.out.println("Divide= "+ div);
       break;
        }
    }   
}
