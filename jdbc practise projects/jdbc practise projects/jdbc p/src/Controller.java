import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Controller {
    Scanner sc = new Scanner(System.in);
    Student student = new Student();
    public boolean addStudent(Connection con) throws SQLException {

        String query = "INSERT INTO student (name, age, class) VALUES (?, ?, ?)";
        System.out.println("Enter Student name :");
        student.name = sc.nextLine();
        System.out.println("Enter STudent class :");
        student.class1=sc.nextLine();
        System.out.println("Enter Student age :");
        student.age=sc.nextInt();
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, student.name);
        pst.setInt(2, student.age);
        pst.setString(3, student.class1);

        int rowsAffected = pst.executeUpdate();
        return rowsAffected > 0;
    }
}
