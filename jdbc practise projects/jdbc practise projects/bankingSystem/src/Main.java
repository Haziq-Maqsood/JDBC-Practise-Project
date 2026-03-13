

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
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
            controller ctrl = new controller();
            System.out.println("enter choice :");
            int c = sc.nextInt();
            switch (c) {
                case 1:
                    ctrl.showbank(con);
                    break;
                case 2:
                    ctrl.addbank(con);
                    break;
                case 3:
                    ctrl.delbank(con);
                    break;
                default:
                    System.out.println("wrong choice!");
            }


        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("MySQL JDBC Driver not found.");
        }
    }
}