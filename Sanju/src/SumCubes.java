import java.util.*;
public class SumCubes {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter three radius");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int s=a*a*a+b*b*b+c*c*c;
        System.out.println("Sum of cubes= "+ s);
    }
   
}
