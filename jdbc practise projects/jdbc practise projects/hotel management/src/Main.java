
import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException, InterruptedException {
        String url = "jdbc:mysql://127.0.0.1:3306/my_db";
        String username = "root";
        String password = "asd123ewq@#$";
        method m=new method();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        Connection con;
        try {
            con = DriverManager.getConnection(url, username, password);
            System.out.println("connected to database");

            Scanner sc;
            while (true) {
                System.out.println();
                System.out.println("HOTEL MANAGEMENT SYSTEM :\n");
                sc = new Scanner(System.in);
                System.out.print("1. Reserve a room\t\t");
                System.out.print("2. View Reservations\n");
                System.out.print("3. Get Room Number\t\t");
                System.out.print("4. Update Reservations\n");
                System.out.print("5. Delete Reservations\t\t");
                System.out.print("6. Check out\n");
                System.out.println("\no\t\t0. Exit\n");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        m.reserveRoom(con, sc);
                        Thread.sleep(5000);
                        break;
                    case 2:
                        m.viewReservations(con);
                        Thread.sleep(5000);
                        break;
                    case 3:
                        m.getRoomNumber(con, sc);
                        Thread.sleep(5000);
                        break;
                    case 4:
                        m.updateReservation(con, sc);
                        Thread.sleep(5000);
                        break;
                    case 5:
                        m.deleteReservation(con, sc);
                        Thread.sleep(5000);
                        break;
                    case 6:
                        m.check_out(con, sc);
                        Thread.sleep(5000);
                        break;
                    case 0:
                        m.exit();
                        sc.close();
                        return;
                }
            }
        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }
}