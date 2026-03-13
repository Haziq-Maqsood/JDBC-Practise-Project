import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class manager {
    private Connection con;
    private Scanner sc;

    public manager(Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
    }

    public void login() {
        while (true) {

            System.out.println("1. update Booking");
            System.out.println("2. update country");
            System.out.println("3. add country");
            System.out.println("4. view Bookings");
            System.out.println("0. Exit");
            System.out.println("Enter your Choice : ");
            int c = sc.nextInt();
            switch (c) {
                case 1:
                    updateBooking();
                    break;
                case 2:
                    updateCountry();
                    break;
                case 3:
                    addCountry();
                    break;
                case 4:
                    viewbookings();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid Choice !!!");
                    break;
            }
        }
    }

    private void viewbookings() {
        try {
            PreparedStatement ps = con.prepareStatement("select *from booking");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("+-------------------------------------------------------+");
                long id = rs.getLong("T_id");
                String name = rs.getString("customer_name");
                String r_name = rs.getString("reciever_name");
                String r_adres = rs.getString("R_address");
                String country = rs.getString("country");
                String status = rs.getString("status");
                long r_no = rs.getLong("R_num");
                double price = rs.getDouble("price");
                double w = rs.getDouble("weight");
                String date = rs.getTimestamp("book_date").toString();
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
                System.out.println("+-------------------------------------------------------+");
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    private void addCountry() {
        sc.nextLine();
        System.out.println("Country name : ");
        String country = sc.nextLine();
        System.out.println("5_kg =");
        double kg5 = sc.nextDouble();
        System.out.println("10_kg =");
        double kg10 = sc.nextDouble();
        System.out.println("15_kg =");
        double kg15 = sc.nextDouble();
        System.out.println("25_kg =");
        double kg25 = sc.nextDouble();
        try {
            PreparedStatement ps = con
                    .prepareStatement("insert into country(country,5_kg,10_kg, 15_kg,25_kg) values(?,?,?,?,?)");
            ps.setString(1, country);
            ps.setDouble(2, kg5);
            ps.setDouble(3, kg10);
            ps.setDouble(4, kg15);
            ps.setDouble(5, kg25);
            int ar = ps.executeUpdate();
            if (ar > 0) {
                System.out.println("Country Added.");
            } else {
                System.out.println("Country Not Added.");

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void updateCountry() {
        sc.nextLine();
        System.out.println("Enter Country you want to update :");
        String country = sc.nextLine();
        System.out.println("5_kg =");
        double kg5 = sc.nextDouble();
        System.out.println("10_kg =");
        double kg10 = sc.nextDouble();
        System.out.println("15_kg =");
        double kg15 = sc.nextDouble();
        System.out.println("25_kg =");
        double kg25 = sc.nextDouble();
        try {
            PreparedStatement ps = con
                    .prepareStatement("update country set 5_kg=? ,10_kg=?, 15_kg=?,25_kg=? where country=?");
            ps.setDouble(1, kg5);
            ps.setDouble(2, kg10);
            ps.setDouble(3, kg15);
            ps.setDouble(4, kg25);
            ps.setString(5, country);
            int ar = ps.executeUpdate();
            if (ar > 0) {
                System.out.println("Record updated.");
            } else {
                System.out.println("Record Not updated.");

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    private void updateBooking() {
        System.out.println("Enter Tracking ID to update :");
        long id = sc.nextLong();
        sc.nextLine();
        System.out.println("Enter Shippment Status");
        String status = sc.nextLine();
        try {
            PreparedStatement ps = con.prepareStatement("update booking set status=? where T_id=?");
            ps.setString(1, status);
            ps.setLong(2, id);
            int ar = ps.executeUpdate();
            if (ar > 0) {
                System.out.println("Status updated");
            } else {

                System.out.println("Status not update");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
