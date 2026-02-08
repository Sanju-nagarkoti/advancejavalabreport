package RMI;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class areaserver {
    public static void main(String[] args) {
        try {
            // Start RMI registry
            LocateRegistry.createRegistry(1099);

            areaImpl obj = new areaImpl();

            // Bind object to name
            Naming.rebind("rmi://localhost/CircleService", obj);

            System.out.println("Server is ready.");
        } catch (Exception e) {
            System.out.println("Server exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
