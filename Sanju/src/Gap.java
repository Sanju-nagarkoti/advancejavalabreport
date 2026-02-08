
public class Gap {
    public static void main(String[] args) {
        int sp=1;
        for(int i=5; i>=1; i=i-2)
        {
            for(int k=1; k<=sp; k++)
            {
                System.out.print(" ");
            }
                for(int j=1; j<=i; j++)
                {
                    System.out.print("*");
                }
            System.out.println();
            sp++;
            }
        }
    }
    
