import java.util.Scanner;
public class SumofLastDigit {
    public static void main(String[] args) {
        int a[]=new int[10];
        int sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 10 numbers");
        for(int i=0; i<a.length; i++)
        {
            a[i]=sc.nextInt();
            if(a[i]%10==1){
                sum=sum+a[i];
            }
        }
        System.out.println("sum of elements="+ sum);
    }
    
}
