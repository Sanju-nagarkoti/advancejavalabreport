import java.rmi.*;
import java.rmi.server.*;
public class CalcImpl extends UnicastRemoteObject implements CalcInterface {
   public CalcImpl() throws RemoteException{
       
   }
   public int add(int a , int b) throws RemoteException{
       return a+b;
   }
   public int sub(int a, int b) throws RemoteException{
       return a-b;
   }
}
