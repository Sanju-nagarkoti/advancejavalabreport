import java.util.Scanner;
public class Diagonal {
    public static void main(String[] args) {
           Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of matrix(n*n):");
        int n=sc.nextInt();
        int[][]a=new int[n][n];
        System.out.println("enter the elements of the matrix");
        for(int i=0; i<n; i++)
        {
            for(int j=0; j<n; j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
            System.out.println("The matrix is:");
            for(int i=0; i<n; i++)
            {
                for(int j=0; j<n; j++)
                {
                    System.out.print(a[i][j]+" ");
                }
                System.out.println();
            }
            System.out.println("the diagonal elements are:");
            for(int i=0; i<n;i++)
            {
                System.out.print(a[i][i]+" ");
            }
            
            System.out.println();
            
    }
}
