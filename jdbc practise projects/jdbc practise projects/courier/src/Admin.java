import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Admin {
    private Connection con;
    private Scanner sc;
    public Admin(Connection con,Scanner sc){
        this.con=con;
        this.sc=sc;
    }

    public String admi(){
        System.out.println("**** WELCOME ****");
        System.out.println("\n Enter your E-mail :");
        String email=sc.nextLine();
        System.out.println("Enter your Password :");
        String password=sc.nextLine();


        try {
            PreparedStatement ps=con.prepareStatement("select post from admin where email=? and password=?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
            return rs.getString("post");
            }else{
                return null;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        
        
        
        return null;
    }






}
