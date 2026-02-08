import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Wordserv {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);  // Start RMI registry on port 1099
            WordLengthImpl obj = new WordLengthImpl();

            Naming.rebind("rmi://localhost/WordLengthService", obj);

            System.out.println("Server is ready.");
        } catch (Exception e) {
            System.out.println("Server exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
