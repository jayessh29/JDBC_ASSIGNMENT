//  Write a program that executes a SELECT query and processes the ResultSet to display records from the database. 




package lab;

import java.sql.*;

public class RESULTSET {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM employees");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");
                System.out.println(id + " - " + name + " - " + salary);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}