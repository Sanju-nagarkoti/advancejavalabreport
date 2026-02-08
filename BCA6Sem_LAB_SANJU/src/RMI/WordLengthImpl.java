import RMI.WordLength;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class WordLengthImpl extends UnicastRemoteObject implements WordLength {

    protected WordLengthImpl() throws RemoteException {
        super();
    }

    public int getLength(String word) throws RemoteException {
        if (word == null) return 0;
        return word.length();
    }
}
