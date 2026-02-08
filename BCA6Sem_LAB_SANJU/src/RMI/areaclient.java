package RMI;

import java.rmi.Naming;
import java.util.Scanner;

public class areaclient {
    public static void main(String[] args) {
        try {
            area stub = (area) Naming.lookup("rmi://localhost/CircleService");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter radius: ");
            double radius = sc.nextDouble();

            double area = stub.calculateArea(radius);

            System.out.println("Area of circle with radius " + radius + " = " + area);

        } catch (Exception e) {
            System.out.println("Client exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
