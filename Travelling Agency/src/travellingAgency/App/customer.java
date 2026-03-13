package travellingAgency.App;

import java.sql.*;
import java.util.Scanner;

public class customer {
    Connection con;
    Scanner sc;
    dataHolder dh;

    public customer(dataHolder dh, Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
        this.dh = dh;
    }
    public boolean login() {
        try {
            String query = "select * from Customer where name=? and password=?";
            PreparedStatement ps = con.prepareStatement(query);
            System.out.print("Enter Your username : ");
            String name = sc.nextLine();
            dh.setC_name(name);
            System.out.print("\nEnter Your Password : ");
            String pass = sc.nextLine();
            dh.setPassword(pass);
            ps.setString(1, name);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Login Successfull!!!");
                customerInfo();
                return true;
            } else {
                System.out.println("Username / password miss-match");
                return false;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public boolean signup() {
        try {
            String query = "INSERT INTO Customer (name, age, gender, phone, mail, address,password) VALUES (?,?,?,?,?,?,?);";
            PreparedStatement ps = con.prepareStatement(query);
            System.out.print("Enter Your username : ");
            String name = sc.nextLine();
            System.out.print("\nEnter Your Password : ");
            String pass = sc.nextLine();
            System.out.print("\nEnter Your Age : ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("\nEnter Your Gender : \n Male \n Female \n other");
            String gender = sc.nextLine();
            System.out.print("\nEnter Your Phone Number : ");
            String phone = sc.nextLine();
            sc.nextLine();
            System.out.print("\nEnter Your mail : ");
            String mail = sc.nextLine();
            System.out.print("\nEnter Your Address : ");
            String address = sc.nextLine();
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, phone);
            ps.setString(5, mail);
            ps.setString(6, address);
            ps.setString(7, pass);
            dh.setPassword(pass);
            dh.setC_name(name);
            int re = ps.executeUpdate();
            if (re > 0) {
                char s[] = {'S', 'i', 'g', 'n', 'í', 'n', 'g', ' ', 'y', 'o', 'u', ' ', 'u', 'p', '.', '.', '.'};
                for (int i = 0; i < s.length; i++) {
                    Thread.sleep(500);
                    System.out.print(s[i] + "\t");
                }
                System.out.println("Signup Succesfull!!!");
                System.out.println("Remember your username and password.");
                return true;
            } else {
                System.out.println("There was an error!!!");
                return false;
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void customerInfo() {
        try {
            String query = "select * from Customer where name=? and password=?";
            PreparedStatement ps = con.prepareStatement(query);
            String name = dh.getC_name();
            String pass = dh.getPassword();
            ps.setString(1, name);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("customer_id");
                dh.setC_id(id);
                String phone = rs.getString("phone");
                dh.setC_phone(phone);
                dh.setGender(rs.getString("gender"));
                String mail = rs.getNString("mail");
                dh.setC_mail(mail);
                System.out.println("customer");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
