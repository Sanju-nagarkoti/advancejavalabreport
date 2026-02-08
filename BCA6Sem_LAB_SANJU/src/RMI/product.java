package RMI;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface product extends Remote {
    int getProduct(int a, int b) throws RemoteException;
}
