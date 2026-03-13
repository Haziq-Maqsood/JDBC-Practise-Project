import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class hospitalManagementSystem {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/hospital";
    private static final String username = "root";
    private static final String password = "haxiq889";

    public static void main(String[] args) throws Exception {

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
            patient p = new patient(con, sc);
            doctor d = new doctor(con);
            Appointment A = new Appointment(p, d, con, sc);

            while (true) {
                System.out.print("1. add Patient\t\t");
                System.out.print("2. view Patient\n");
                System.out.print("3. view Doctor\t\t");
                System.out.print("4. Book Appointment\n");
                System.out.print("5. view Appointments\t");
                System.out.print("6. Exit");
                System.out.print("\nEnter Your choice :");
                int c = sc.nextInt();
                switch (c) {
                    case 1:
                        p.addPatient();
                        break;
                    case 2:
                        p.viewPatient();
                        break;
                    case 3:
                        d.viewDoctor();
                        break;
                    case 4:
                        A.bookAppointment();

                        break;
                    case 5:
                    sc.nextLine();
                    System.out.println("Enter Appointment  Date(YYYY-MM-DD):");
                    String date=sc.nextLine();
                        A.viewAppointment(date);

                        break;
                    case 6:
                        char[] e = { 'E', 'x', 'i', 't', 'i', 'n', 'g', '.', '.', '.' };
                        for (int i = 0; i < e.length; i++) {
                            System.out.print(e[i]);
                            Thread.sleep(150);
                        }
                        return;

                    default:
                        System.out.println("Invalid Choice !");
                        break;
                }

            }

        } catch (SQLException | InterruptedException e) {

            e.printStackTrace();

        }
    }

}
