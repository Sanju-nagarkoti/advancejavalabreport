import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/CookieServlet")
public class cookies5 extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get input
        String username = request.getParameter("username");

        // FIX: remove spaces (no encoding used)
        username = username.replace(" ", "_");

        // Write cookie
        Cookie c = new Cookie("username", username);
        c.setMaxAge(60 * 60); // 1 hour
        response.addCookie(c);

        out.println("<h3>Cookie Stored</h3>");
        out.println("<h3>Cookies from User:</h3>");

        // Read cookies
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie ck : cookies) {
                out.println(ck.getName() + " : " + ck.getValue() + "<br>");
            }
        }
    }
}
