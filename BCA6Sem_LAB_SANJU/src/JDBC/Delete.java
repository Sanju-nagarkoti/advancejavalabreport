package JDBC;

import java.sql.*;
public class Delete {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bca62082";
        String username="root";
        String password = "";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url,username,password);
              String query="DELETE FROM STUDENTDB where id = 101";
               
            Statement st = con.createStatement();
            st.execute(query);
            con.close();
        }catch(Exception ex){
            System.out.println(ex);
        }
    }
}
