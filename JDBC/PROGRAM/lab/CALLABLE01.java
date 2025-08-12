// Write a Java program that calls the stored procedure using CallableStatement and demonstrates how to pass parameters and retrieve results.

package lab;

import java.sql.*;

public class CallStoredProcedure {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb"; // Change DB name if needed
        String user = "root"; // MySQL username
        String password = ""; // MySQL password

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            // Prepare CallableStatement
            CallableStatement cs = conn.prepareCall("{CALL getEmployeeFullName(?, ?)}");

            // Set IN parameter (Employee ID)
            cs.setInt(1, 1); // Example: fetch for employee with id = 1

            // Register OUT parameter
            cs.registerOutParameter(2, Types.VARCHAR);

            // Execute stored procedure
            cs.execute();

            // Retrieve OUT parameter value
            String fullName = cs.getString(2);
            System.out.println("Employee Full Name: " + fullName);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}