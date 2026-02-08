//3. creating client

import java.rmi.registry.*;
public class Client {
    public static void main(String[] args) {
        try{
        Registry reg = LocateRegistry.getRegistry("localhost",1099);
        AreaCircle ob =(AreaCircle)reg.lookup("genz");
            System.out.println("Area of circle is"+ ob.area(4.5));
    }catch(Exception ex){
        ex.printStackTrace();
    }
}
}