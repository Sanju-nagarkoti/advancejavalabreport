import java.util.*;
class Area{
    private double length;
    private double breadth;
    public Area(double length, double breadth){
        this.length=length;
        this.breadth=breadth;
    }
        public double returnArea(){
          return length*breadth;  
        }
    
}
public class Rectangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ener length of rectangle:");
        double length=sc.nextDouble();
        System.out.println("enter breadth of rectangle:");
        double breadth=sc.nextDouble();
        Area rect=new Area(length, breadth);
        System.out.println("Area of retangle:"+rect.returnArea());
        
    }
    
}
