package lab;
// Modify the program to use PreparedStatement for parameterized queries. 

import java.sql.*;

public classPREPADSTATMENT {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            // Insert
            PreparedStatement psInsert = conn.prepareStatement("INSERT INTO employees (name, salary) VALUES (?, ?)");
            psInsert.setString(1, "Jane Smith");
            psInsert.setDouble(2, 60000);
            psInsert.executeUpdate();

            // Update
            PreparedStatement psUpdate = conn.prepareStatement("UPDATE employees SET salary=? WHERE name=?");
            psUpdate.setDouble(1, 65000);
            psUpdate.setString(2, "Jane Smith");
            psUpdate.executeUpdate();

            // Select
            PreparedStatement psSelect = conn.prepareStatement("SELECT * FROM employees");
            ResultSet rs = psSelect.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getDouble("salary"));
            }

            // Delete
            PreparedStatement psDelete = conn.prepareStatement("DELETE FROM employees WHERE name=?");
            psDelete.setString(1, "Jane Smith");
            psDelete.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
