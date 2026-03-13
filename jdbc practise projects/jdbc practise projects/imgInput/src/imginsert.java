import java.io.FileInputStream;
// import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

// import javax.naming.spi.DirStateFactory.Result;

public class imginsert {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://127.0.0.1:3306/my_db";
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
            System.out.println("Enter Your Choice :");
            System.out.println("1. Image Enter");
            System.out.println("2. Image Retrieve");
            Scanner sc = new Scanner(System.in);
            int c = sc.nextInt();
            switch (c) {
                case 1:
                    img_input(con);
                    break;
                case 2:
                    img_output(con);
                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }

    private static void img_input(Connection con) {
        String img_path = "C:\\Users\\HP\\OneDrive\\Pictures\\Saved Pictures\\IMG_20211126_073824_069.jpg";
        String query = "insert into img(img) values(?)";

        try {
            FileInputStream fis = new FileInputStream(img_path);
            byte[] im = new byte[fis.available()];
            fis.read(im);
            PreparedStatement ps = con.prepareStatement(query);
            ps.setBytes(1, im);
            int r = ps.executeUpdate();
            if (r > 0) {
                System.out.println("image inserted");
            } else {
                System.out.println("image not inserted");
            }
            fis.close();

        } catch (IOException | SQLException e) {

            e.printStackTrace();
        }

    }

    private static void img_output(Connection con) {
        String folder = "C:\\Users\\HP\\OneDrive\\Desktop\\img\\";
        String query = "select img from img where id=?";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, 6);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                byte[] img = rs.getBytes("img");
                String path = folder + "img123.jpg";
                try {
                    OutputStream os = new FileOutputStream(path);
                        os.write(img);
                        System.out.println("Image Retrieved.");
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            } else {
                System.out.println("Image not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
