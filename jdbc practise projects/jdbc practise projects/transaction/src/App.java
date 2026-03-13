import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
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
            con.setAutoCommit(false);
            try{
                Scanner sc=new Scanner(System.in);
                System.out.println("Enter your account NO :");
                String acc1=sc.nextLine();
                System.out.println("Enter benificery account NO :");
                String acc2=sc.nextLine();
                // sc.nextLine();

                System.out.println("Enter amount :");
                double amount=sc.nextDouble();
            String withdraw="update acc set bal=bal-? where acc_no=?";
            String deposit="update acc set bal=bal+? where acc_no=?";
            PreparedStatement wps=con.prepareStatement(withdraw);
            wps.setString(2, acc1);
            wps.setDouble(1, amount);
            PreparedStatement dps=con.prepareStatement(deposit);
            dps.setString(2, acc2);
            dps.setDouble(1, amount);
           int w= wps.executeUpdate();
           int d= dps.executeUpdate();
           if(w>0&&d>0){
            con.commit();
            System.out.println("Transaction SuccesFull");
           }else{
            con.rollback();
            System.out.println("Transation Failed");
           }
            }catch(SQLException e){
                con.rollback();
                System.out.println("Transaction Failed");
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }
    }
}
