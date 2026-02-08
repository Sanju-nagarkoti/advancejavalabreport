import javax.servlet.http.*;
import java.io.*;
import javax.servlet.annotation.*;

@WebServlet("/reversing")
public class Reverse extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int num = Integer.parseInt(request.getParameter("num"));
        int rev = 0;
        int temp = num;

        while (temp != 0) {
            rev = rev * 10 + temp % 10;
            temp = temp / 10;
        }

        out.println("<html><body>");
        out.println("The submitted number is: " + num + "<br>");
        out.println("Reversed number is: " + rev);
        out.println("</body></html>");
    }
}
