//WAP to input id,name,address,age of 5 students and insert(save) into a table.
import java.sql.*;
import java.util.Scanner;

public class lab3q1 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/labsem6";
        String username = "root";
        String password = "";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "INSERT INTO student(id,name,address,age) VALUES (?,?,?,?)";
            PreparedStatement st = con.prepareStatement(query);

            for (int i = 1; i <= 5; i++) {
                System.out.println("Enter Student " + i + " details");

                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Address: ");
                String address = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();

                st.setInt(1, id);
                st.setString(2, name);
                st.setString(3, address);
                st.setInt(4, age);

                st.executeUpdate();
            }

            System.out.println("5 students inserted successfully.");

            st.close();
            con.close();
            sc.close();

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}
