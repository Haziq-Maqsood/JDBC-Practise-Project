package travellingAgency.App;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
    private static void begin() {
        try {
            System.out.print("+--------------------------------------------------------------+\n" +
                    "|                       HM Travels                             |\n" +
                    "+--------------------------------------------------------------+\n");
            Thread.sleep(500);
            System.out.print("|                                                              |\n" +
                    "|    Explore the World with Us!                                |\n" +
                    "|    Your Journey Begins Here...                               |\n" +
                    "|                                                              |\n");
            Thread.sleep(500);
            System.out.println("|   +------------------------------------------------------+   |\n" +
                    "|   |                                                      |   |\n" +
                    "|   |                * SPECIAL OFFERS *                    |   |\n" +
                    "|   |      - Maldives Getaway: $999/person                 |   |\n" +
                    "|   |      - European Tour: $1,499/person                  |   |\n" +
                    "|   |      - Asian Adventure: $1,199/person                |   |\n" +
                    "|   |                                                      |   |\n" +
                    "|   |    [image: tropical beach]                           |   |\n" +
                    "|   |                                                      |   |\n" +
                    "|   |    Call Now: 1-800-HM-TRAVEL                         |   |\n" +
                    "|   |    www.hmtravels.com                                 |   |\n" +
                    "|   +------------------------------------------------------+   |\n");
            Thread.sleep(500);
            System.out.print("|                                                              |\n" +
                    "|    Why Choose Us?                                            |\n" +
                    "|    ✓ Best Price Guarantee                                    |\n" +
                    "|    ✓ 24/7 Customer Support                                   |\n" +
                    "|    ✓ 500+ Destinations Worldwide                             |\n");
            Thread.sleep(500);
            System.out.print("|                                                              |\n" +
                    "|    Customer Testimonials:                                    |\n" +
                    "|    \"Best vacation ever!\" - John D.                           |\n" +
                    "|    \"Flawless organization!\" - Sarah M.                       |\n" +
                    "|                                                              |\n" +
                    "|    Follow us:@HM-TRAVLES & TOURS                             |\n" +
                    "|                                                              |\n");
            Thread.sleep(500);
            System.out.println("|    +---------------------------+                             |\n" +
                    "|    |    BOOK NOW!              |                             |\n" +
                    "|    +---------------------------+                             |\n" +
                    "|                                                              |\n" +
                    "+--------------------------------------------------------------+");
            Thread.sleep(500);
        }catch (InterruptedException e){e.printStackTrace();}
    }

    private static Connection database(Connection con) {
        try {
            String url = "jdbc:mysql://localhost:3306/travelling_agency";
            String user = "root";
            String pass = "haxiq889";
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
            if (con != null) {
                System.out.println("Connected to database");
            } else {
                System.out.println("failed to connect");
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
            System.out.println("driver not found");
        }
        return con;
    }

    public void exit() {
        try {
            char s[] = {'É', 'x', 'í', 't', 'í', 'n', 'g', '.', '.', '.'};
            for (int i = 0; i < s.length; i++) {
                Thread.sleep(500);
                System.out.print(s[i] + "\t");
            }
            System.exit(0);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Connection con = null;
        con = database(con);
        dataHolder dh = new dataHolder();
        Scanner sc = new Scanner(System.in);
        customer c = new customer(dh, con, sc);
        Reservation R = new Reservation(dh, con, sc);
        while (true) {
            System.out.println("|    +---------------------------+                             |\n" +
                            "|    |    HM-Travels             |                             |\n" +
                            "|    +---------------------------+                             |\n");
            System.out.println("1. Login");
            System.out.println("2. signup");
            System.out.println("3. Exit");
            System.out.print("Enter your choice : ");
            int cd = sc.nextInt();
            sc.nextLine();
            switch (cd) {
                case 1:
                    if (c.login()) {
                        begin();
                        R.Interface();
                    }
                    break;
                case 2:
                    c.signup();
                    break;
                case 3:
                    App a = new App();
                    a.exit();
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}


