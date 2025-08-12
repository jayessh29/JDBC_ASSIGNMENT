
// Create a program that inserts, updates, selects, and deletes data using Statement. 


package lab;

import java.sql.*;

public class CRUD {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {

            // Insert
            stmt.executeUpdate("INSERT INTO employees (name, salary) VALUES ('John Doe', 50000)");

            // Update
            stmt.executeUpdate("UPDATE employees SET salary = 55000 WHERE name='John Doe'");

            // Select
            ResultSet rs = stmt.executeQuery("SELECT * FROM employees");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getDouble("salary"));
            }

            // Delete
            stmt.executeUpdate("DELETE FROM employees WHERE name='John Doe'");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}