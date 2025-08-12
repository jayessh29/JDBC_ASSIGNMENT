//  Write a Java program that connects to a MySQL database and executes a simple query to retrieve all records from a table.
  

package lab;

import java.sql.*;

public class RETRIVE {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";

        String query = "SELECT * FROM persons";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("ID | First Name | Last Name | Email");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                                   rs.getString("fname") + " | " +
                                   rs.getString("lname") + " | " +
                                   rs.getString("email"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}