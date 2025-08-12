// Write a Java program that performs the following operations on a MySQL database: 
//Insert a new record. 
//Update an existing record. 
//Select and display records. 
  //Delete a record.

package lab;

import java.sql.*;

public class CRUD_02 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb"; // change db name if needed
        String user = "root"; // your MySQL username
        String password = ""; // your MySQL password

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            // 1️⃣ INSERT
            String insertSQL = "INSERT INTO employees (name, salary) VALUES (?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertSQL)) {
                ps.setString(1, "John Doe");
                ps.setDouble(2, 55000);
                ps.executeUpdate();
                System.out.println("✅ Record inserted.");
            }

            // 2️⃣ UPDATE
            String updateSQL = "UPDATE employees SET salary = ? WHERE name = ?";
            try (PreparedStatement ps = conn.prepareStatement(updateSQL)) {
                ps.setDouble(1, 60000);
                ps.setString(2, "John Doe");
                ps.executeUpdate();
                System.out.println("✅ Record updated.");
            }

            // 3️⃣ SELECT
            String selectSQL = "SELECT * FROM employees";
            try (PreparedStatement ps = conn.prepareStatement(selectSQL);
                 ResultSet rs = ps.executeQuery()) {
                System.out.println("\n📋 Employee Records:");
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " | " +
                                       rs.getString("name") + " | " +
                                       rs.getDouble("salary"));
                }
            }

            // 4️⃣ DELETE
            String deleteSQL = "DELETE FROM employees WHERE name = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteSQL)) {
                ps.setString(1, "John Doe");
                ps.executeUpdate();
                System.out.println("✅ Record deleted.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
