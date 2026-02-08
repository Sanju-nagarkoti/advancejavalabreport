import java.sql.*;
public class InsertRecord {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bca62082";
        String username="root";
        String password = "";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url,username,password);
//            String query="insert into student(id,name,address,faculty) values(101,'Ram','BKT', 'BCA')";
//              String query="insert into student(id,name,address,faculty) values(102,'Rama','BKT', 'BBA'),(103,'Raman','Ktm','BSW')";
                String query="update student set address='Patan' where id=102";
            Statement st = con.createStatement();
            st.execute(query);
            con.close();
        }catch(Exception ex){
            System.out.println(ex);
        }
    }
}
