// Write a Java program that performs the following CRUD operations: 
// Insert a new record. 
// Update an existing record. 
// Select and display records. 
// Delete a record from the database.



package lab;

import java.sql.*;

public class FullCRUOPERATION {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            // INSERT
            String insertSQL = "INSERT INTO employees (name, salary) VALUES (?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertSQL)) {
                ps.setString(1, "Alice");
                ps.setDouble(2, 70000);
                ps.executeUpdate();
                System.out.println("Inserted: Alice");
            }

            // UPDATE
            String updateSQL = "UPDATE employees SET salary=? WHERE name=?";
            try (PreparedStatement ps = conn.prepareStatement(updateSQL)) {
                ps.setDouble(1, 75000);
                ps.setString(2, "Alice");
                ps.executeUpdate();
                System.out.println("Updated salary for Alice");
            }

            // SELECT
            String selectSQL = "SELECT * FROM employees";
            try (PreparedStatement ps = conn.prepareStatement(selectSQL);
                 ResultSet rs = ps.executeQuery()) {
                System.out.println("ID | Name | Salary");
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " | " +
                                       rs.getString("name") + " | " +
                                       rs.getDouble("salary"));
                }
            }

            // DELETE
            String deleteSQL = "DELETE FROM employees WHERE name=?";
            try (PreparedStatement ps = conn.prepareStatement(deleteSQL)) {
                ps.setString(1, "Alice");
                ps.executeUpdate();
                System.out.println("Deleted Alice");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}