//create a RMI application to add and subtract two integers.
// 1. Create a remote interface
import java.rmi.*;
public interface CalcInterface extends Remote {
    public int add(int a , int b) throws RemoteException;
    public int sub(int a , int b) throws RemoteException;
}
