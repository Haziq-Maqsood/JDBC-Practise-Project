import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class method {
   private Connection con;
    private Scanner sc;
public method(Connection con,Scanner sc){
    this.con=con;
    this.sc=sc;
}
public void addProduct(){sc.nextLine();
    System.out.println("Enter Product Name :");
    String name=sc.nextLine();
    System.out.println("Enter Price :");
    double Price=sc.nextDouble();sc.nextLine();
    System.out.println("Category : ");
    String category=sc.nextLine();
    System.out.println("Eneter Company :");
    String company=sc.nextLine();
    try {
        PreparedStatement ps=con.prepareStatement("insert into products(name,price,category,company) values(?,?,?,?)");
        ps.setString(1, name);
        ps.setDouble(2, Price);
        ps.setString(3, category);
        ps.setString(4, company);
        int ar=ps.executeUpdate();
        if (ar>0) {
            System.out.println("Data Entered");
        } else {
            System.out.println("Failed !!!");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
public void viewProduct(){sc.nextLine();
    try {
        PreparedStatement ps=con.prepareStatement("select *from products");
        ResultSet rs=ps.executeQuery();
        System.out.println("+----+-----------------------+-------------------+-------------------+----------------------+");
        System.out.println("| ID | Name                  | Price             | Ctegory           | Company              |");
        System.out.println("+----+-----------------------+-------------------+-------------------+----------------------+");
        while (rs.next()) {
            int id=rs.getInt("id");
            String name=rs.getString("name");
            double Price=rs.getDouble("price");
            String category=rs.getNString("category"); 
            String company=rs.getNString("company");
            System.out.printf("| %-2d | %-21s | %-17f | %-17s | %-20s |\n",id,name,Price,category,company);   
            
        }
        System.out.println("+----+-----------------------+-------------------+-------------------+----------------------+");


    } catch (SQLException e) {
        e.printStackTrace();
    }
}
public void updateProduct(){sc.nextLine();
    System.out.println("Enter Product Id:");
    int id =sc.nextInt();sc.nextLine();
    System.out.println("Enter Product Name :");
    String name=sc.nextLine();
    System.out.println("Enter Price :");
    double Price=sc.nextDouble();sc.nextLine();
    System.out.println("Category : ");
    String category=sc.nextLine();
    System.out.println("Eneter Company :");
    String company=sc.nextLine();
    try {
        PreparedStatement ps=con.prepareStatement("update products set name=?,price=?,category=?,company=? where id=?");
        ps.setString(1, name);
        ps.setDouble(2, Price);
        ps.setString(3, category);
        ps.setString(4, company);
        ps.setInt(5, id);
        int ar=ps.executeUpdate();
        if (ar>0) {
            System.out.println("Updated");
        } else {
            System.out.println("ID doesnt Exist");
            
        }
        
    } catch (SQLException e) {

        e.printStackTrace();
    }
}
public void deleteProduct(){sc.nextLine();
    System.out.println("Enter Id to Delete :");
    int id =sc.nextInt();
    try {
        PreparedStatement ps=con.prepareStatement("Delete from products where id=?");
        ps.setInt(1, id);
        int ar=ps.executeUpdate();
        if (ar>0) {
            System.out.println("Deleted");
        } else {
            System.out.println("ID doesnt Exist");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}





}
