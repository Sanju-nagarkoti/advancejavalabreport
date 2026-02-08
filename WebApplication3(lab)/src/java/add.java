import javax.servlet.http.*;
import java.io.*;
import javax.servlet.annotation.*;

@WebServlet("/adding")
public class add extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        response.setContentType("text/html");

        int a = Integer.parseInt(request.getParameter("num1"));
        int b = Integer.parseInt(request.getParameter("num2"));
        int sum = 0;

        try {
            PrintWriter out = response.getWriter();

            out.println("the submitted number are " + a + "and" +  b);

           sum=a+b;

            out.println("<br>the sumo of two number are " + sum );
            out.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}

   


