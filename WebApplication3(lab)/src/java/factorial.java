import javax.servlet.http.*;
import java.io.*;
import javax.servlet.annotation.*;

@WebServlet("/factor")
public class factorial extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        response.setContentType("text/html");

        int a = Integer.parseInt(request.getParameter("num1"));
        long fact = 1;

        try {
            PrintWriter out = response.getWriter();

            out.println("the submitted number is " + a);

            for (int i = 1; i <= a; i++) {
                fact = fact * i;
            }

            out.println("<br>the factorial of the number is " + fact);
            out.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}

   


