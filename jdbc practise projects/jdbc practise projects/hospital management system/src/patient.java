import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class patient {
    private Connection con;
    private Scanner sc;

    public patient(Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
    }

    public void addPatient() {
        sc.nextLine();
        System.out.println("Enter patient Name :");
        String name = sc.nextLine();
        System.out.println("Enter patient Age :");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter patient gender :");
        String gender = sc.nextLine();
        try {
            PreparedStatement ps = con.prepareStatement("insert into patients(name,age,gender) values(?,?,?)");
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            int ar = ps.executeUpdate();
            if (ar > 0) {
                System.out.println("Patient added succesfully !!!");
            } else {

                System.out.println("Patient does not added !!!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void viewPatient() {
        String query = "select *from patients";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("+-----+---------------+-----+----------+");
            System.out.println("| ID  | Name          | Age | Gender   |");
            System.out.println("+-----+---------------+-----+----------+");
            while (rs.next()) {
                String name = rs.getString("name");
                String gender = rs.getString("gender");
                int age = rs.getInt("age");
                int id = rs.getInt("id");
                System.out.printf("| %-3d | %-13s | %-3d | %-8s |\n", id, name, age, gender);

            }
            System.out.println("+-----+---------------+-----+----------+");
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public boolean getPatient(int id) {
        String query = "select *from patients where id=?";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;

            } else {
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;

    }

}
