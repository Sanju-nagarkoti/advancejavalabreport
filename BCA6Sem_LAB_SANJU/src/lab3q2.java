//WAP to input id of the student and delete the record matching that id.
import java.sql.*;
import java.util.Scanner;

public class lab3q2 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/labsem6";
        String username = "root";
        String password = "";

        Scanner sc = new Scanner(System.in);

        try {
            // 1. Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create Connection
            Connection con = DriverManager.getConnection(url, username, password);

            // 3. Input student id
            System.out.print("Enter Student ID to delete: ");
            int id = sc.nextInt();

            // 4. SQL delete query
            String query = "DELETE FROM student WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            // 5. Execute delete
            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Record deleted successfully.");
            } else {
                System.out.println(" No record found with this ID.");
            }

            // 6. Close connections
            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
