import java.sql.Connection;
import java.sql.DriverManager;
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
           Scanner sc=new Scanner(System.in);
           method m=new method(con, sc);
           while (true) {
           System.out.println("Welcome :-"); 
           System.out.println("1. View Product");
           System.out.println("2. Add Product");
           System.out.println("3. Delete Product");
           System.out.println("4. Update Product");
           System.out.println("0. Exit");
           System.out.println("\n Enter Your Choice :");
           switch (sc.nextInt()) {
            case 1:
                m.viewProduct();
                break;
           case 2:
           m.addProduct();
           break;
           case 3:
           m.deleteProduct();
           break;
           case 4:
           m.updateProduct();
           break;
           case 0:
           char[] e = { 'E', 'x', 'i', 't', 'i', 'n', 'g', '.', '.', '.' };
           for (int i = 0; i < e.length; i++) {
               System.out.print(e[i]);
               Thread.sleep(150);
           }
        
               return;
            default:
                break;
           }
           }
     


           
           }catch(SQLException | InterruptedException e){

               System.out.println(e.getMessage());

       }
 

    }
}
