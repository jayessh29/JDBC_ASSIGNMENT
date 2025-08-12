
 //Create a simple Swing GUI with input fields for id, fname, lname, and email. 

// Implement CRUD operations (Insert, Update, Select, Delete) using JDBC and MySQL. 


package lab;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SWING extends JFrame {
    JTextField tfId, tfFname, tfLname, tfEmail;
    JButton btnInsert, btnUpdate, btnSelect, btnDelete;
    JTextArea output;

    Connection conn;

    public SwingCRUDApp() {
        setTitle("Swing JDBC CRUD");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        tfId = new JTextField(5);
        tfFname = new JTextField(10);
        tfLname = new JTextField(10);
        tfEmail = new JTextField(15);

        btnInsert = new JButton("Insert");
        btnUpdate = new JButton("Update");
        btnSelect = new JButton("Select");
        btnDelete = new JButton("Delete");

        output = new JTextArea(10, 40);
        output.setEditable(false);

        add(new JLabel("ID:")); add(tfId);
        add(new JLabel("First Name:")); add(tfFname);
        add(new JLabel("Last Name:")); add(tfLname);
        add(new JLabel("Email:")); add(tfEmail);
        add(btnInsert); add(btnUpdate); add(btnSelect); add(btnDelete);
        add(new JScrollPane(output));

        connectDB();
        addActions();
    }

    void connectDB() {
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    void addActions() {
        btnInsert.addActionListener(e -> insertRecord());
        btnUpdate.addActionListener(e -> updateRecord());
        btnSelect.addActionListener(e -> selectRecords());
        btnDelete.addActionListener(e -> deleteRecord());
    }

    void insertRecord() {
        String sql = "INSERT INTO persons (id, fname, lname, email) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Integer.parseInt(tfId.getText()));
            ps.setString(2, tfFname.getText());
            ps.setString(3, tfLname.getText());
            ps.setString(4, tfEmail.getText());
            ps.executeUpdate();
            output.append("Inserted record\n");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    void updateRecord() {
        String sql = "UPDATE persons SET fname=?, lname=?, email=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tfFname.getText());
            ps.setString(2, tfLname.getText());
            ps.setString(3, tfEmail.getText());
            ps.setInt(4, Integer.parseInt(tfId.getText()));
            ps.executeUpdate();
            output.append("Updated record\n");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    void selectRecords() {
        String sql = "SELECT * FROM persons";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            output.append("ID | First Name | Last Name | Email\n");
            while (rs.next()) {
                output.append(rs.getInt("id") + " | " +
                              rs.getString("fname") + " | " +
                              rs.getString("lname") + " | " +
                              rs.getString("email") + "\n");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    void deleteRecord() {
        String sql = "DELETE FROM persons WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Integer.parseInt(tfId.getText()));
            ps.executeUpdate();
            output.append("Deleted record\n");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SwingCRUDApp().setVisible(true);
    }
}
