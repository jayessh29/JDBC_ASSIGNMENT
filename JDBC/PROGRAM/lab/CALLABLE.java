// Write a Java program that uses CallableStatement to call this stored procedure. 

// Demonstrate how to pass IN parameters and retrieve OUT parameters.

package lab;

import java.sql.*;

public class CALLABLE {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            // Prepare callable statement for stored procedure
            CallableStatement cs = conn.prepareCall("{CALL getEmployeeFullName(?, ?)}");

            // IN parameter: Employee ID
            cs.setInt(1, 1); // Example: fetch full name for employee with id=1

            // OUT parameter: Full name
            cs.registerOutParameter(2, Types.VARCHAR);

            // Execute stored procedure
            cs.execute();

            // Retrieve OUT parameter
            String fullName = cs.getString(2);
            System.out.println("Employee Full Name: " + fullName);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
