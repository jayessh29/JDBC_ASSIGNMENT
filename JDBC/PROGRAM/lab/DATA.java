
// Write a program that retrieves and displays metadata information about your database using DatabaseMetaData. 



// Display database name, version, list of tables, and supported SQL features.


package lab;

import java.sql.*;

public class DATA {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            DatabaseMetaData metaData = conn.getMetaData();

            // Display basic DB info
            System.out.println("Database Name: " + metaData.getDatabaseProductName());
            System.out.println("Database Version: " + metaData.getDatabaseProductVersion());
            System.out.println("Driver Name: " + metaData.getDriverName());
            System.out.println("Driver Version: " + metaData.getDriverVersion());

            // List tables
            System.out.println("\nTables in the database:");
            ResultSet tables = metaData.getTables(null, null, "%", new String[] {"TABLE"});
            while (tables.next()) {
                System.out.println("- " + tables.getString("TABLE_NAME"));
            }

            // Check supported SQL features
            System.out.println("\nSupports Transactions? " + metaData.supportsTransactions());
            System.out.println("Supports Batch Updates? " + metaData.supportsBatchUpdates());
            System.out.println("Supports Stored Procedures? " + metaData.supportsStoredProcedures());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}