package RMI;
import java.rmi.Naming;

public class Wordclient {
    public static void main(String[] args) {
        try {
            WordLength stub = (WordLength) Naming.lookup("rmi://localhost/WordLengthService");

            String word = "HelloWorld";  // You can change this or take input
            int length = stub.getLength(word);

            System.out.println("Length of '" + word + "' is: " + length);
        } catch (Exception e) {
            System.out.println("Client exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
