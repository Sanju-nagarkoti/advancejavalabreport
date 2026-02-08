
import java.util.Scanner;
public class GreatestSmallest {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
  int[] a = new int[10];
        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int greatest = a[0];
        int smallest =a[0];
        for (int i = 1; i <a.length; i++) {
            if (a[i] > greatest) {
                greatest = a[i];
            }
            if (a[i] < smallest) {
                smallest = a[i];
            }
        }
        System.out.println("The greatest number is: " + greatest);
        System.out.println("The smallest number is: " + smallest);
        
    
    }
}