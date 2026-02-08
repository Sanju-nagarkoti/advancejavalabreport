package RMI;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class areaImpl extends UnicastRemoteObject implements area {

    protected areaImpl() throws RemoteException {
        super();
    }

    public double calculateArea(double radius) throws RemoteException {
        return Math.PI * radius * radius;
    }
}


