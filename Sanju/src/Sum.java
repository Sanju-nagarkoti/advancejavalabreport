import java.util.*;
public class Sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int s=0;
        for(int i=1; i<n; i++)
        {
            s=i+s;
        }
        System.out.println("sum of numbers is "+s);
    }
}
