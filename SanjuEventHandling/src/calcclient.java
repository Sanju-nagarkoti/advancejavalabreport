import java.rmi.registry.*;
public class calcclient  {
    public static void main(String[] args) {
        try{
        Registry reg = LocateRegistry.getRegistry("localhost",1099);
        CalcInterface ob=(CalcInterface)reg.lookup("Calc");
            System.out.println("Addition is "+ob.add(2,3));
            System.out.println("Subtraction is "+ob.sub(7,3));
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
