package JDBC;

import java.sql.*;
public class Student {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bca62082";
        String username="root";
        String password = "";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url,username,password);
              String query="insert into Studentdb(id,name,address,age) values(101,'Rama','BKT', 25),(102,'Raman','Ktm',23),(103,'Raman','Ktm',23),(104,'Raman','Ktm',23),(105,'Raman','Ktm',23)";
      
               
            Statement st = con.createStatement();
            st.execute(query);
            con.close();
        }catch(Exception ex){
            System.out.println(ex);
        }
    }
}