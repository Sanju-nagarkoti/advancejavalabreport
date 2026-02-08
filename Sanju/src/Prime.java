public class Prime {
    public static void main(String[] args) {
        for(int n=100; n<=200; n++)
        {
            int x=0;
            for(int i=2; i<n/2; i++)
            {
                if(n%i==0)
                {
                    x=1;
                    break;
                }
            }
            if(x==0)
            {
                System.out.println(n);
            }
        }
    }
    
}
