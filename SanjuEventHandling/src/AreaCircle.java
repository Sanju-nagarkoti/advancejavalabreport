//create a RMI application in which client sends radius of circle to the server and server responsey by sending area of circle
// 1. Create a remote interface
import java.rmi.*;
public interface AreaCircle extends Remote {
    public double area(double radius) throws RemoteException;
}
