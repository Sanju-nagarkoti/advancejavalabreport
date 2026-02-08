import java.io.*;
import java.sql.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/StudentServlet")
public class studentrecord extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String address = req.getParameter("address");
        String faculty = req.getParameter("faculty");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentrecord",
                "root",
                ""
            );

            PreparedStatement ps =
                con.prepareStatement("insert into student values(?,?,?,?)");

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, address);
            ps.setString(4, faculty);

            ps.executeUpdate();
            out.println("Record saved successfully");

            con.close();
        } catch (Exception e) {
            out.println(e);
        }
    }
}
