import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        String url="jdbc:mysql://127.0.0.1:3306/my_db";
                String username="root";
        String password="asd123ewq@#$";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("driver loaded");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection con= DriverManager.getConnection(url,username,password);
            System.out.println("Connected to the database");
            String query="select *from Student";
            Statement stat=con.createStatement();
            ResultSet rs= stat.executeQuery(query);
            while (rs.next()){
                int id= rs.getInt("id");
                String name = rs.getNString("Name");
                System.out.println(id+name);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }

    }
}