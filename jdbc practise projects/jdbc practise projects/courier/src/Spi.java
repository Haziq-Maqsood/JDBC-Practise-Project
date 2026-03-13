import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Spi {
    private Connection con;
    private Scanner sc;

    public Spi(Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
    }

    public void login() {
        while (true) {
            System.out.println(" **** MENU ****\n");
            System.out.println("1. Add Booking");
            System.out.println("2. Track Booking");
            System.out.println("0. Exit");
            System.out.println("Enter your Choice : ");
            int c = sc.nextInt();
            switch (c) {
                case 1:
                    addBooking();
                    break;
                case 2:
                    trackBooking();
                    break;
                case 0:
                    return;

                default:
                    System.out.println("Invalid choice !!!");
                    break;
            }
        }
    }

    private void trackBooking() {
        System.out.println("Enter Tracking ID :");
        long id = sc.nextLong();
        try {
            PreparedStatement ps = con.prepareStatement("Select *from booking where T_id=?");
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            System.out.println("+-------------------------------------------------------+");
            while (rs.next()) {
                String name = rs.getString("customer_name");
                String r_name = rs.getString("reciever_name");
                String r_adres = rs.getString("R_address");
                String country = rs.getString("country");
                String status = rs.getString("status");
                long r_no = rs.getLong("R_num");
                double price = rs.getDouble("price");
                double w = rs.getDouble("weight");
                String date=rs.getTimestamp("book_date").toString();
                System.out.printf("| ->T-ID             : %-32d |\n", id);
                System.out.printf("| ->Booking Date     : %-32s |\n", date);
                System.out.printf("| ->Name             : %-32s |\n", name);
                System.out.printf("| ->Reciever Name    : %-32s |\n", r_name);
                System.out.printf("| ->Reciever address : %-32s |\n", r_adres);
                System.out.printf("| ->Reciever Number  : %-32d |\n", r_no);
                System.out.printf("| ->Country          : %-32s |\n", country);
                System.out.printf("| ->Status           : %-32s |\n", status);
                System.out.printf("| ->Price            : %-32f |\n", price);
                System.out.printf("| ->Weight           : %-32f |\n", w);
            }
            System.out.println("+-------------------------------------------------------+");
        } catch (SQLException e) {

        }
    }

    public void addBooking() {
        long id = id();
        sc.nextLine();
        System.out.print("Enter Company Name(if any) :");
        String companyName = sc.nextLine();
        System.out.print("\n Customer Name :");
        String C_name = sc.nextLine();
        System.out.print("\nCutomer CNIC :");
        long CNIC = sc.nextLong();
        sc.nextLine();
        System.out.print("\nAddress :");
        String address = sc.nextLine();
        System.out.print("\ncustomer Number :");
        long no = sc.nextLong();
        sc.nextLine();
        System.out.print("\nRecipient Name :");
        String R_name = sc.nextLine();
        System.out.print("\nReciepient Address :");
        String R_address = sc.nextLine();
        System.out.print("\nReciepient number :");
        long R_no = sc.nextLong();
        sc.nextLine();
        System.out.print("\nReciepient's Country :");
        String counry = sc.nextLine();
        System.out.print("\nWeight of Parcel :");
        double weight = sc.nextDouble();
        sc.nextLine();
        System.out.print("\nDescription :");
        String descr = sc.nextLine();
        String status = "Booked ,Pakistan";
        Double price = Price(counry, weight);
        try {
            PreparedStatement ps = con.prepareStatement(
                    "insert into booking(T_id, company_name, customer_name, CNIC, Address, num, reciever_name, R_address, R_num, country, weight, detail,status,price) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
            ps.setLong(1, id);
            ps.setString(2, companyName);
            ps.setString(3, C_name);
            ps.setLong(4, CNIC);
            ps.setString(5, address);
            ps.setLong(6, no);
            ps.setString(7, R_name);
            ps.setString(8, R_address);
            ps.setLong(9, R_no);
            ps.setString(10, counry);
            ps.setDouble(11, weight);
            ps.setNString(12, descr);
            ps.setNString(13, status);
            ps.setDouble(14, price);
            int ar = ps.executeUpdate();
            if (ar > 0) {
                System.out.println("Shippment Booked with Tracking ID ="+id);
            } else {
                System.out.println("Error !!!!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    private double Price(String country, double weight) {
        double w1 = 5.01;
        double w2 = 10.01;
        double w3 = 15.01;
        double w4 = 25.01;
        String d = "5_kg";
        String w = "5_kg";
        double pd = 0.0;
        int h = 0;
        if (Double.compare(weight, w1) < 0) {
            w = "select 5_kg from country where country=?";
            d = "5_kg";
        } else if (Double.compare(weight, w2) < 0) {
            w = "select 10_kg from country where country=?";
            d = "10_kg";
        } else if (Double.compare(weight, w3) < 0) {
            w = "select 15_kg from country where country=?";
            d = "15_kg";
        } else if (Double.compare(weight, w4) < 0) {
            w = "select 25_kg from country where country=?";
            d = "25_kg";
        } else {
            System.out.println("Greater then 25\n Special weight");
            w = "select 25_kg from country where country=?";
            d = "25_kg";
            h = 1;
        }

        try {
            PreparedStatement ps = con.prepareStatement(w);
            ps.setString(1, country);
            ResultSet rs = ps.executeQuery();
            rs.next();
            if (h == 0) {
                pd = rs.getDouble(d);
                return pd;
            } else {
                System.out.println("Amount Greater then 25 kg \n enter new price manually:");
                pd = sc.nextDouble();
                return pd;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pd;
    }

    public long id() {
        try {

            PreparedStatement ps = con.prepareStatement("select T_id from booking order by T_id desc limit 1");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                long last_id = rs.getInt("T_id");
                return last_id + 1;
            } else {
                return 1000100;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1000100;

    }

}
