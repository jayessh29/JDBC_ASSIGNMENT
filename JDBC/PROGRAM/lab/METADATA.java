// Write a program that retrieves and displays column names, types, and count of a ResultSet using ResultSetMetaData. 


// Use a SELECT query to display this metadata for a specific table.



package lab;

import java.sql.*;

public class METADATA {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";

        String query = "SELECT * FROM employees"; // You can choose specific table/columns

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData rsMeta = rs.getMetaData();
            int columnCount = rsMeta.getColumnCount();

            System.out.println("Number of columns: " + columnCount);
            System.out.println("Column Details:");

            for (int i = 1; i <= columnCount; i++) {
                System.out.println("Column " + i + ": " + rsMeta.getColumnName(i) +
                                   " | Type: " + rsMeta.getColumnTypeName(i) +
                                   " | Display Size: " + rsMeta.getColumnDisplaySize(i));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
