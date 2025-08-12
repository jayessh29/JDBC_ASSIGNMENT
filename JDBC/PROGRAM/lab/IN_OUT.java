
//Create a stored procedure in MySQL with IN and OUT parameters (e.g., a procedure that takes an employee ID as input and returns the employee's full name as output).



package lab;

import java.sql.*;

public class IN_OUT{
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            CallableStatement cs = conn.prepareCall("{CALL getEmployeeFullName(?, ?)}");
            cs.setInt(1, 1); // IN parameter: employee ID
            cs.registerOutParameter(2, Types.VARCHAR); // OUT parameter

            cs.execute();

            String fullName = cs.getString(2);
            System.out.println("Full Name: " + fullName);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}