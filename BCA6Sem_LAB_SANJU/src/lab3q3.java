import java.sql.*;
import java.util.Scanner;

public class lab3q3 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/labsem6";
        String username = "root";
        String password = "";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Age: ");
            int age = sc.nextInt();

            String query = "UPDATE student SET age = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, age);
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            if (result > 0)
                System.out.println("Record updated successfully.");
            else
                System.out.println("No record found for given ID.");

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
