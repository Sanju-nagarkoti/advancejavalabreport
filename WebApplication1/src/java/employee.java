import javax.servlet.http.*;
import java.io.*;
import javax.servlet.annotation.*;
import java.sql.*;
@WebServlet("/emp")
public class employee extends HttpServlet{
    protected void doPost(HttpServletRequest request, HttpServletResponse response){
        response.setContentType("text/html");
        
        int empid=Integer.parseInt(request.getParameter("empid"));
        String name=request.getParameter("name");
        String address = request.getParameter("address");
        String post = request.getParameter("post");
        double salary=Double.parseDouble(request.getParameter("salary"));
        
         String url = "jdbc:mysql://localhost:3306/employeelist";
         String username="root";
         String password="";
         
         try{
             Class.forName("com.mysql.jdbc.Driver");
             Connection con= DriverManager.getConnection(url,username,password);
             String sql = "insert into employees(empid,name,address,post,salary)values(?,?,?,?,?)";
             PreparedStatement pst=con.prepareStatement(sql);
             pst.setInt(1, empid);
             pst.setString(2, name);
             pst.setString(3,address);
             pst.setString(4,post);
             pst.setDouble(5, salary);
             pst.execute();
             con.close();    
             }catch(Exception ex){
                 ex.printStackTrace();
             }
    }
    
}
