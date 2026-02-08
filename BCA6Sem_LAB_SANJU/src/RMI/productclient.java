package RMI;

import java.rmi.Naming;
import java.util.Scanner;

public class productclient {
    public static void main(String[] args) {
        try {
            product stub = (product) Naming.lookup("rmi://localhost/MultiplyService");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter first number: ");
            int a = sc.nextInt();
            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            int product = stub.getProduct(a, b);

            System.out.println("Product of " + a + " and " + b + " = " + product);

        } catch (Exception e) {
            System.out.println("Client exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
