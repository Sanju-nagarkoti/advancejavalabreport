import javax.servlet.http.*;
import java.io.*;
import javax.servlet.annotation.*;
import java.sql.*;

@WebServlet("/save")
public class SaveStudent extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response){
        response.setContentType("text/html");
        
        int id = Integer.parseInt(request.getParameter("ID"));
        String name = request.getParameter("Name");
        String faculty = request.getParameter("Faculty");
        String address = request.getParameter("Address");
        
        String url = "jdbc:mysql://localhost:3306/bca62082";
        String username = "root";
        String password = "";
        
        try{
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection(url,username,password);
            String sql = "insert into student (id,name,faculty,address)values(?,?,?,?)";
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setInt(1, id);
            pst.setString(2,name);
            pst.setString(3,faculty);
            pst.setString(4, address);
            pst.execute();
            con.close();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
