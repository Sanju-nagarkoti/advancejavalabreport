import javax.servlet.http.*;
import java.io.*;
import javax.servlet.annotation.*;
@WebServlet("/answer")
public class form extends HttpServlet{
    protected void doGet(HttpServletRequest request, HttpServletResponse response){
        response.setContentType("text/html");
        String n=request.getParameter("name");
        try{
            PrintWriter out=response.getWriter();
            out.println("name is:"+ n);
            out.println("the reverse of name is " + n.length());
            out.println(n.toUpperCase());
            StringBuffer sb =new StringBuffer(n);
            out.println(sb.reverse().toString());
            out.close();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
