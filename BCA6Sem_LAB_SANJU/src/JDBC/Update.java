package JDBC;

import java.sql.*;
public class Update {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bca62082";
        String username="root";
        String password = "";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url,username,password);
              String query="UPDATE studentdb SET age = 25 WHERE id = 104";
               
            Statement st = con.createStatement();
            st.execute(query);
            con.close();
        }catch(Exception ex){
            System.out.println(ex);
        }
    }
}
