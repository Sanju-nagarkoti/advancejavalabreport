import javax.servlet.http.*;
import java.io.*;
import javax.servlet.annotation.*;
@WebServlet("/result")
public class allnumbers extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response){
        response.setContentType("text/html");
        int a=Integer.parseInt(request.getParameter("num1"));
        int b=Integer.parseInt(request.getParameter("num2"));
        try{
            PrintWriter out=response.getWriter();
            out.println("the numbers between " + a+ " and " + b +" are " );
            for(int i=a; i<=b; i++){
                out.println("<br>" + i + " ");
            }
            out.close();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
