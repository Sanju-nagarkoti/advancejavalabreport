package RMI;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface WordLength extends Remote {
    int getLength(String word) throws RemoteException;
}
