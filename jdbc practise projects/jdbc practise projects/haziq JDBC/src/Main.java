

import java.sql.*;


public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/my_db";
        String username = "root";
        String password = "asd123ewq@#$";
        String query = "Select *from Student1;";
        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("driver loaded");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("connection successful");
            Statement stat = con.createStatement();
            ResultSet rs = stat.executeQuery(query);
            while (rs.next()) {
                int id = rs.getInt("id");
                int marks = rs.getInt("marks");
                String name = rs.getNString("Name");
                String Class = rs.getNString("class");
                System.out.println("===========================");
                System.out.println("ID :" + id);
                System.out.println("Name :" + name);
                System.out.println("marks :" + marks);
                System.out.println("Class :" + Class);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }
}