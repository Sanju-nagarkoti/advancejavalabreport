package RMI;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class productimpl extends UnicastRemoteObject implements product {

    protected productimpl() throws RemoteException {
        super();
    }

    public int getProduct(int a, int b) throws RemoteException {
        return a * b;
    }
}
