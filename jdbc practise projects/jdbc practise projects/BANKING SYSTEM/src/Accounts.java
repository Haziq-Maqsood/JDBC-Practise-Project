import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import javax.management.RuntimeErrorException;

public class Accounts {
    private Connection con;
    private Scanner sc;

    public Accounts(Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
    }

    public long open_account(String email) {

        if (!account_exist(email)) {
            String open_acc = "insert into accounts(acc_no,full_name,email,balance,pin) values(?,?,?,?,?) ";
            sc.nextLine();
            System.out.println("Enter Name :");
            String name = sc.nextLine();
            System.out.println("Enter initial amount :");
            double amount = sc.nextDouble();
            sc.nextLine();
            System.out.println("Enter pin :");
            String pin = sc.nextLine();
            try {
                long accountNumber = generateAccountNumber();
                PreparedStatement ps = con.prepareStatement(open_acc);

                ps.setLong(1, accountNumber);
                ps.setString(2, name);
                ps.setString(3, email);
                ps.setDouble(4, amount);
                ps.setString(5, pin);
                int ar = ps.executeUpdate();
                if (ar > 0) {
                    return accountNumber;
                } else {
                    throw new RuntimeException("Account Creation Failed");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

        }
        throw new RuntimeErrorException(null, "Account Already Exist");

        // return 0;

    }

    public long generateAccountNumber() {
        try {

            PreparedStatement ps = con.prepareStatement("select acc_no from accounts order by acc_no desc limit 1");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                long last_account_number = rs.getLong("acc_no");
                return last_account_number + 1;
            } else {
                return 1000100;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1000100;

    }

    public boolean account_exist(String email) {
        String query = "select acc_no from accounts where email=?";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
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

    public long getAccount_number(String email) {
        String query = "select acc_no from accounts where email=?";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getLong("acc_no");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        throw new RuntimeErrorException(null, "Account number doesnt Exist");
    }
}
