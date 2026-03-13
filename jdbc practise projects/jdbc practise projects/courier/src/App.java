import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://127.0.0.1:3306/courier";
        String username = "root";
        String password = "asd123ewq@#$";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("connected to database");
            Scanner sc = new Scanner(System.in);
            Admin admin = new Admin(con, sc);
            Spi SPI = new Spi(con, sc);
            manager Manager = new manager(con, sc);

            String l = admin.admi();

            if (l != null) {
                if (l.equals("SPI")) {
                    SPI.login();
                    char[] e = { 'E', 'x', 'i', 't', 'i', 'n', 'g', '.', '.', '.' };
                    for (int i = 0; i < e.length; i++) {
                        System.out.print(e[i]);
                        Thread.sleep(150);
                    }
                } else {
                    Manager.login();
                    char[] e = { 'E', 'x', 'i', 't', 'i', 'n', 'g', '.', '.', '.' };
                    for (int i = 0; i < e.length; i++) {
                        System.out.print(e[i]);
                        Thread.sleep(150);
                    }
                }

            } else {
                System.out.println("Wrong E-mail / Password !!!");
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }
}
