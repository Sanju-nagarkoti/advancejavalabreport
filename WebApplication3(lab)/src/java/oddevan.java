import javax.servlet.http.*;
import java.io.*;
import javax.servlet.annotation.*;
@WebServlet("/checking")
public class oddevan extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response){
        response.setContentType("text/html");
        int a =Integer.parseInt(request.getParameter("num"));
        try{
            PrintWriter out=response.getWriter();
            out.println("the submitted number is " + a);
            if(a%2==0){
                out.println("<br>the number is even");
            }
            else{
                out.println("<br>the number is odd");
            }
            out.close();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
