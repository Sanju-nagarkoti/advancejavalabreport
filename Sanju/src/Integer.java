import java.util.*;
public class Integer {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first integer");
        int num1=sc.nextInt();
        System.out.println("enter second integer");
        int num2=sc.nextInt();
        try{
            double result=divide(num1,num2);
            System.out.println("result of division:"+result);
        }catch(ArithmeticException e){
            System.out.println("Errror: Division by zero is not allowed");
        }
    }
        public static double divide(int num1, int num2){
           if(num2==0){
               throw new ArithmeticException("Division by zero is not allowed");
               
           } 
           return(double)num1/num2;
        }
}
