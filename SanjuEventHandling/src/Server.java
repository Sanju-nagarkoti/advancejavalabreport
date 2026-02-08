//3. creating server

import java.rmi.registry.*;
public class Server {
    public static void main(String[] args) {
        try{
        CircleAreaImpl ob = new CircleAreaImpl();
        Registry reg = LocateRegistry.createRegistry(1099);
        reg.rebind("genz", ob);
            System.out.println("Server Waiting.......");
    }catch(Exception ex){
        ex.printStackTrace();
    }
}
}