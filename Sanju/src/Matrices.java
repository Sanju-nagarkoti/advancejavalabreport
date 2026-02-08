import java.util.Scanner;
public class Matrices {
    public static void main(String[] args) {
        int sum=0;
        int a[][]=new int[3][4];
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 12 numbers");
        for(int i=0; i<3; i++)
        {
            for(int j=0; j<4; j++)
            {
                a[i][j]=sc.nextInt();
                sum=sum+a[i][j];
            }
        }
        System.out.println("Sum= "+sum );
    }
}
