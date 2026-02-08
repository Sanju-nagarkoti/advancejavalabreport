import java.rmi.registry.*;
public class calcserver  {
    public static void main(String[] args) {
        try{
        CalcImpl ci = new CalcImpl();
        Registry reg = LocateRegistry.createRegistry(1099);
        reg.rebind("Calc", ci);
            System.out.println("Server waiting.......");
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
