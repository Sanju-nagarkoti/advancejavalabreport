import javax.servlet.http.*;
import java.io.*;
import javax.servlet.annotation.*;
import java.sql.*;
@WebServlet("/view")
public class ViewEmployee extends HttpServlet {
     protected void doGet(HttpServletRequest request, HttpServletResponse response){
        response.setContentType("text/html");
        
         String url = "jdbc:mysql://localhost:3306/employeelist";
         String username="root";
         String password="";
         
         try{
            PrintWriter out=response.getWriter();
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection(url,username,password);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("SELECT * FROM employees");
            out.println("<html><body><table>");
            out.println("<tr><th>EmpId</th><th>Name</th><th>Address</th><th>Post</th><th>Salary</th></tr>");
                while(rs.next()) {
                   out.println("<tr>");
                   out.println("<td>" + rs.getInt("empid") + "</td>");
                   out.println("<td>" + rs.getString("name") + "</td>");
                   out.println("<td>" + rs.getString("address") + "</td>");
                   out.println("<td>" + rs.getString("post") + "</td>");
                   out.println("<td>" + rs.getDouble("salary") + "</td>"); 
                   out.println("</tr>");
               }
            out.println("</table></body></html>");
            out.close();
            con.close();
         }catch(Exception ex){
             ex.printStackTrace();
         }
}
}
