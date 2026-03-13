import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class method {
    public  void exit() throws InterruptedException {
        int i = 1;
        System.out.print("Program Ends");
        while (i < 5) {
            System.out.print(".");
            Thread.sleep(500);
            i++;
        }
        System.out.println();
        System.out.println("Thank You For Using Hotel Management System.....");

    }

    public   void deleteReservation(Connection con, Scanner sc) {
        System.out.println("Enter Reservation id :");
        int i = sc.nextInt();
        String query = "Delete from reservations where R_id=" + i + ";";
        try {
            Statement stat = con.createStatement();
            int d = stat.executeUpdate(query);
            if (d > 0) {
                System.out.println("Deleted");
            } else {
                System.out.println("not Deleted");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public  boolean ResExist(Connection con, int i) {
        String query = "select R_id from reservations where R_id=" + i + ";";
        try {
            Statement stat = con.createStatement();
            ResultSet rs = stat.executeQuery(query);
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    public   void updateReservation(Connection con, Scanner sc) {
        System.out.println("Enter Reservation id to update :");
        int i = sc.nextInt();
        sc.nextLine();
        if (!ResExist(con, i)) {
            System.out.println("Reservation does not Exist .");
            return;
        }
        System.out.println("Enter Guest Name :");
        String na = sc.nextLine();
        System.out.println("Enter Guest Room No :");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Guest Contact :");
        String c = sc.nextLine();
        String query = " update reservations set guest_name='" + na + "'," +
                "  room_n0=" + n + "," +
                "  contact='" + c + " '" +
                "  where R_id=" + i + ";";
        // String query="update reservations set guest_name='"+na+"' " +
        // ",room_n0="+n+
        // "',contact='"+c+"'" +
        // "where R_id="+i+";";
        try {
            Statement stat = con.createStatement();
            int d = stat.executeUpdate(query);
            if (d > 0) {
                System.out.println("Update Sucessful");
            } else {
                System.out.println("Update un-Sucessful");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public   void getRoomNumber(Connection con, Scanner sc) {
        System.out.println("Enter Reservation id :");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Guest Name :");
        String name = sc.nextLine();
        String query = " select room_n0 from reservations" +
                "  where R_id=" + id +
                " and" +
                "  guest_name='" + name + "';";

        try {
            Statement stat = con.createStatement();
            ResultSet rs = stat.executeQuery(query);
            if (rs.next()) {
                int r = rs.getInt("room_n0");
                // System.out.println("Reservation found :");//
                System.out.println("Room no :" + r);
            } else {
                System.out.println("Reservation not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public   void viewReservations(Connection con) throws SQLException {
        String query = "select *from reservations;";
        Statement stat = con.createStatement();
        ResultSet rs = stat.executeQuery(query);
        System.out.println("Current Reservations : ");
        System.out.println(
                "+---------------+--------------------+--------+---------------+------------------------+----------------------+");
        System.out.println(
                "| Reservation id| Name               | Room no| Contact       | check_in               | Check_out            |");
        System.out.println(
                "+---------------+--------------------+--------+---------------+------------------------+----------------------+");
        while (rs.next()) {
            int id = rs.getInt("R_id");
            String GuestName = rs.getNString("guest_name");
            int roomNo = rs.getInt("room_n0");
            String contact = rs.getNString("contact");
            String date = rs.getTimestamp("check_in").toString();
            // String CO=" Null ";
            String CO = rs.getNString("check_out");
            System.out.printf("| %-13d | %-18s | %-6d | %-13s | %-22s | %-20s |\n", id, GuestName, roomNo, contact,
                    date, CO);
            // System.out.println("| | | | | | |");
        }
        System.out.println(
                "+---------------+--------------------+--------+---------------+------------------------+----------------------+");

    }

    public   void reserveRoom(Connection con, Scanner sc) {
        try {
            System.out.print("Enter guest name: ");
            String guestName = sc.next();
            sc.nextLine();
            System.out.print("Enter room number: ");
            int roomNumber = sc.nextInt();
            System.out.print("Enter contact number: ");
            String contactNumber = sc.next();

            String sql = "INSERT INTO reservations (guest_name, room_n0, contact,check_out) VALUES ('" + guestName
                    + "',"
                    + roomNumber + ",'" + contactNumber + "','-');";
            try (Statement statement = con.createStatement()) {
                int affectedRows = statement.executeUpdate(sql);
                if (affectedRows > 0) {
                    System.out.println("Reservation successful!");
                } else {
                    System.out.println("Reservation failed.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public   void check_out(Connection con, Scanner sc) {
        System.out.println("Enter Reservation id :");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Guest Name :");
        String name = sc.nextLine();
        String sql = "update  reservations set check_out =current_timestamp() where R_id=" + id + ";";

        String query = " select check_out from reservations" +
                "  where R_id=" + id +
                " and" +
                "  guest_name='" + name + "';";
        int t = ff(con, id);
        if (t == 1) {
            try {
                Statement stat = con.createStatement();
                stat.executeUpdate(sql);

                ResultSet rs = stat.executeQuery(query);
                if (rs.next()) {
                    String co = rs.getTimestamp("check_out").toString();
                    System.out.println(co);
                    System.out.println("\t\t\t\t\tCheck out Succesful\n\n\n");
                    df(con, id);

                    System.out.println(
                            "+---------------+--------------------+--------+---------------+------------------------+----------------------+");

                } else {
                    System.out.println("Reservation not found.");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Already checked out");
        }
    }

    public   int ff(Connection con, int id) {
        int h = 0;
        String SQL = "select check_out from reservations where R_id=" + id + ";";
        try {
            Statement stat = con.createStatement();
            ResultSet rs = stat.executeQuery(SQL);
            while (rs.next()) {

                String k = rs.getString("check_out");
                System.out.println(k);
                String l = "-";
                boolean d = k.equals(l);

                if (d) {
                    h = 1;
                } else {
                    h = 0;
                }

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return h;
    }

    public   void df(Connection con, int id) {

        String query = "select *from reservations where R_id=" + id + ";";
        try {
            Statement stat = con.createStatement();
            ResultSet t = stat.executeQuery(query);
            System.out.println(
                    "+---------------+--------------------+--------+---------------+------------------------+----------------------+");
            System.out.println(
                    "| Reservation id| Name               | Room no| Contact       | check_in               | Check_out            |");
            System.out.println(
                    "+---------------+--------------------+--------+---------------+------------------------+----------------------+");

            if (t.next()) {
                int Id = t.getInt("R_id");
                String GuestName = t.getNString("guest_name");
                int roomNo = t.getInt("room_n0");
                String contact = t.getNString("contact");
                String date = t.getTimestamp("check_in").toString();
                //
                String CO = t.getNString("check_out");
                System.out.printf("| %-13d | %-18s | %-6d | %-13s | %-22s | %-20s |\n", Id, GuestName, roomNo, contact,
                        date, CO);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}