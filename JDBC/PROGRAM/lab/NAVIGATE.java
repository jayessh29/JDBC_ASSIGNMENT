
// Demonstrate how to navigate through the ResultSet using methods like next(), previous(), etc.


package lab;

Import java.sql.*;

public class NAVIGATE {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
             ResultSet rs = stmt.executeQuery("SELECT * FROM employees")) {

            System.out.println("Forward Navigation:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name"));
            }

            System.out.println("\nBackward Navigation:");
            while (rs.previous()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name"));
            }

            if (rs.first()) {
                System.out.println("\nFirst Row: " + rs.getString("name"));
            }

            if (rs.last()) {
                System.out.println("Last Row: " + rs.getString("name"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}