//2. provide implementation class for above remote interface.

import java.rmi.*;
import java.rmi.server.*;
public class CircleAreaImpl extends UnicastRemoteObject implements AreaCircle {
    public CircleAreaImpl() throws RemoteException{
        
    }
    public double area(double radius) throws RemoteException{
        return 3.14*radius*radius;
    }
}
