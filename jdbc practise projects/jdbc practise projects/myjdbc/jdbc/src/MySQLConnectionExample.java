import java.sql.Connection;
import java.sql.*;
import java.sql.DriverManager;

public class MySQLConnectionExample {
    public static void main(String[] args) {
        // Database URL, username, and password
        String url = "jdbc:mysql://localhost:3306/my_db";
        String user = "root";
        String password = "asd123ewq@#$";

        Connection con = null;

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish the con
            con = DriverManager.getConnection(url, user, password);

            // Check if the con is successful
            if (con != null) {
                System.out.println("Connected to the database!");
            } else {
                System.out.println("Failed to connect to the database.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("MySQL JDBC Driver not found.");
        } 
    }
}

