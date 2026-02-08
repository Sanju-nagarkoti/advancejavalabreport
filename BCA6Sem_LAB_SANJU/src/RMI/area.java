package RMI;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface area extends Remote {
    double calculateArea(double radius) throws RemoteException;
}
