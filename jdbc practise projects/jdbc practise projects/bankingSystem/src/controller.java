import java.sql.*;
import java.util.Scanner;

public class controller {
    Scanner sc = new Scanner(System.in);
    bank bnk = new bank();

    public void addbank(Connection con) throws SQLException {

        String query = "INSERT INTO bankingSystem (name, password, amount, accountNo, cnic) VALUES (?, ?, ?,?,?)";
        System.out.println("Enter client name :");
        bnk.setName(sc.nextLine());
        System.out.println("Enter Cnic :");
        bnk.setCNIC(sc.nextLong());
        System.out.println("Enter password:");
        bnk.setPassword(sc.next());
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, bnk.getName());
        pst.setString(2, bnk.getPassword());
        pst.setDouble(3, bnk.getAmount());
        pst.setDouble(4, bnk.getAccNum());
        pst.setLong(5, bnk.getCNIC());
        System.out.println("Client added succesfully.");

        int rowsAffected = pst.executeUpdate();
    }

    public void showbank(Connection con) throws SQLException {
        String query = "select *from bankingSystem;";
        Statement stat = con.createStatement();
        ResultSet rs = stat.executeQuery(query);
        System.out.println("idx ||    Name :              || CNIC :       || Account no :     || Amount :" );
        while (rs.next()) {
            bnk.setName(rs.getNString("name"));
            bnk.setAccNum(rs.getDouble("accountNo"));
            bnk.setAmount(rs.getDouble("amount"));
            bnk.setCNIC(rs.getLong("cnic"));
            int id=rs.getInt("id");
            System.out.println("=====================================================================================================================================================");
            System.out.println("[idx :"+id+" || Name :" + bnk.getName()+" || CNIC :" + bnk.getCNIC()+" || Account no :" + bnk.getAccNum()+" || Amount :" + bnk.getAmount()+"]");
//            System.out.println("CNIC :" + bnk.getCNIC());
//            System.out.println("Account no :" + bnk.getAccNum());
//            System.out.println("Amount :" + bnk.getAmount());
        }
        stat.close();
        rs.close();
        System.out.println("Connection closed!");
    }
    public void delbank(Connection con) throws SQLException {
        String query = "delete from bankingSystem where id = 2;";
        Statement stat = con.createStatement();
        int r = stat.executeUpdate(query);
        if(r>0){
            System.out.println("Suceesful");
        }else {
            System.out.println("oops!");
        }
        stat.close();
        System.out.println("Connection closed!");
    }
}

