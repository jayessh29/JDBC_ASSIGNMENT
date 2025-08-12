
//  Implement these queries in Java using JDBC.





package lab;

import java.sql.*;

public class IMPLEMENT{
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            // Insert
            String insertSQL = "INSERT INTO employees (name, salary) VALUES (?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertSQL)) {
                ps.setString(1, "Michael Scott");
                ps.setDouble(2, 90000);
                ps.executeUpdate();
                System.out.println("Inserted Michael Scott");
            }

            // Update
            String updateSQL = "UPDATE employees SET salary=? WHERE name=?";
            try (PreparedStatement ps = conn.prepareStatement(updateSQL)) {
                ps.setDouble(1, 95000);
                ps.setString(2, "Michael Scott");
                ps.executeUpdate();
                System.out.println("Updated salary");
            }

            // Select with condition
            String selectSQL = "SELECT * FROM employees WHERE salary > ?";
            try (PreparedStatement ps = conn.prepareStatement(selectSQL)) {
                ps.setDouble(1, 50000);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " | " +
                                       rs.getString("name") + " | " +
                                       rs.getDouble("salary"));
                }
            }

            // Delete
            String deleteSQL = "DELETE FROM employees WHERE name=?";
            try (PreparedStatement ps = conn.prepareStatement(deleteSQL)) {
                ps.setString(1, "Michael Scott");
                ps.executeUpdate();
                System.out.println("Deleted Michael Scott");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}