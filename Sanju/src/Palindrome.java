public class Palindrome {
    public static void main(String[] args) {
        int r,a;
        for(int n=100; n<=500; n++)
        {
         int s=0;
         a=n;
         while(a>0)
         {
             r=a%10;
             s=s*10+r;
             a=a/10;
         }
         if(s==n)
                System.out.print(n+" ");
        }
    }
    
}
