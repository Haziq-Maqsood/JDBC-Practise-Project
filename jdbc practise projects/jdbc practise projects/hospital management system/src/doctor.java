import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class doctor {
    private Connection con;

    public doctor(Connection con) {
        this.con = con;

    }

    public void viewDoctor() {
        String query = "select *from doctors";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("+-----+---------------+---------------------+");
            System.out.println("| ID  | Name          | Specialization      |");
            System.out.println("+-----+---------------+---------------------+");
            while (rs.next()) {
                String name = rs.getString("name");
                String special = rs.getString("special");
                int id = rs.getInt("id");
                System.out.printf("| %-3d | %-13s | %-19s |\n", id, name, special);

            }
            System.out.println("+-----+---------------+---------------------+");
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public boolean getDoctor(int id) {
        String query = "select *from doctors where id=?";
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
