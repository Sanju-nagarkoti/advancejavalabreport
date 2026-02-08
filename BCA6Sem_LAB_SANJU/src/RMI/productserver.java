package RMI;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class productserver {
    public static void main(String[] args) {
        try {
            // Start RMI registry
            LocateRegistry.createRegistry(1099);

            productimpl obj = new productimpl();

            // Bind object with a name
            Naming.rebind("rmi://localhost/MultiplyService", obj);

            System.out.println("Server is ready.");
        } catch (Exception e) {
            System.out.println("Server exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
