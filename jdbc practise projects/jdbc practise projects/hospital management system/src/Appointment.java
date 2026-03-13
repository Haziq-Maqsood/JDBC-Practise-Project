
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Appointment {
    Connection con;
    private Scanner sc;
    private patient p;
    private doctor d;

    public Appointment(patient p, doctor d, Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
        this.p = p;
        this.d = d;
    }

    public void bookAppointment() {
        System.out.println("Enter Patient id :");
        int p_id = sc.nextInt();
        System.out.println("Enter Doctor id :");
        int d_id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Appointment  Date(YYYY-MM-DD): ");
        String date = sc.nextLine();
        System.out.println();
        if (p.getPatient(p_id) && d.getDoctor(d_id)) {
            if (avail(date, d_id)) {
                String query = "Insert into appointment(P_id,D_id,app_date) values(?,?,?)";
                try {
                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setInt(1, p_id);
                    ps.setInt(2, d_id);
                    ps.setString(3, date);
                    int ar = ps.executeUpdate();
                    if (ar > 0) {
                        System.out.println("Appointment Succesfull");
                    } else {
                        System.out.println("Appointment not Succesfull");

                    }
                } catch (SQLException e) {

                    e.printStackTrace();
                }

            } else {
                System.out.println("Doctor not available !!!");
            }
        } else {
            System.out.println("Wrong ID !!!");
        }

    }
    public void viewAppointment(String date){
            String query="select *from appointment where app_date=?";
            try {
                PreparedStatement ps=con.prepareStatement(query);
                ps.setString(1, date);
                ResultSet rs=ps.executeQuery();
                
            System.out.println("+-----+------------+-----------+----------------------+");
            System.out.println("| ID  | Patient id | Doctor id | Date                 |");
            System.out.println("+-----+------------+-----------+----------------------+");
            while (rs.next()) {
                int id=rs.getInt("id");
                int p_id=rs.getInt("P_id");
                int d_id=rs.getInt("D_id");
                System.out.printf("| %3d | %10d | %9d | %20s |\n",id,p_id,d_id,date);
                
            }
            System.out.println("+-----+------------+-----------+----------------------+");
                
            } catch (SQLException e) {
                e.printStackTrace();
            }
    }

    private boolean avail(String date, int d_id) {
        String query = "select app_date from appointment where D_id=?";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, d_id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {

                String date2 = rs.getDate("app_date").toString();
                if (date.equals(date2)) {

                    return false;
                } else {

                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return true;

    }

}
