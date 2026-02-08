  import java.util.*;
public class ArrayIndexOutofBoundsException {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[]numbers={10,20,30,40,50};
        System.out.println("enter an array index");
        int i=sc.nextInt();
        try{
            System.out.println(numbers[i]);
        }catch(ArrayIndexOutofBoundsException e){
            System.out.println(e);
        }
    }
}
