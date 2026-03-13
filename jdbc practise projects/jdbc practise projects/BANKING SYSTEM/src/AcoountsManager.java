import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AcoountsManager {
    private Connection con;
    private Scanner sc;

    public AcoountsManager(Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
    }

    public void credit_money(long accountNumber) throws SQLException {
        sc.nextLine();
        System.out.println("Enter Amount : ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter pin :");
        String pin = sc.nextLine();
        try {
            con.setAutoCommit(false);
            if (accountNumber != 0) {
                PreparedStatement ps = con.prepareStatement("Select *from accounts where acc_no=? and  pin=?");
                ps.setLong(1, accountNumber);
                ps.setString(2, pin);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    String c_querry = "Update accounts set balance = balance + ? where acc_no = ? ";
                    PreparedStatement ps1 = con.prepareStatement(c_querry);
                    ps1.setDouble(1, amount);
                    ps1.setLong(2, accountNumber);
                    int ar = ps1.executeUpdate();
                    if (ar > 0) {
                        System.out.println("Rs." + amount + "credited Succesfully.");
                        con.commit();
                        con.setAutoCommit(true);
                        return;
                    } else {
                        System.out.println("Transaction Failed!");
                        con.rollback();
                        con.setAutoCommit(true);
                    }
                } else {
                    System.out.println("Invalid pin");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        con.setAutoCommit(true);
    }

    public void debit_money(long accountNumber) throws SQLException {
        sc.nextLine();
        System.out.println("Enter Amount : ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter pin :");
        String pin = sc.nextLine();
        try {
            con.setAutoCommit(false);
            if (accountNumber != 0) {
                PreparedStatement ps = con.prepareStatement("Select *from accounts where acc_no=? and  pin=?");
                ps.setLong(1, accountNumber);
                ps.setString(2, pin);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    double c_balance = rs.getDouble("balance");
                    if (amount <= c_balance) {
                        String c_querry = "Update accounts set balance = balance - ? where acc_no = ? ";
                        PreparedStatement ps1 = con.prepareStatement(c_querry);
                        ps1.setDouble(1, amount);
                        ps1.setLong(2, accountNumber);
                        int ar = ps1.executeUpdate();
                        if (ar > 0) {
                            System.out.println("Rs." + amount + "debited Succesfully.");
                            con.commit();
                            con.setAutoCommit(true);
                            return;
                        } else {
                            System.out.println("Transaction Failed!");
                            con.rollback();
                            con.setAutoCommit(true);
                        }
                    } else {
                        System.out.println("Insufficient Fund");
                    }
                } else {
                    System.out.println("Invalid pin");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        con.setAutoCommit(true);
    }

    public void transfer_money(long sender_Acc) throws SQLException {
        sc.nextLine();
        System.out.println("Enter Reciever Account number :");
        long R_accNo = sc.nextLong();
        System.out.println("Enter Amount :");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter pin :");
        String pin = sc.nextLine();
        try {
            con.setAutoCommit(false);
            if (sender_Acc != 0 && R_accNo != 0) {
                PreparedStatement ps = con.prepareStatement("select *from accounts where acc_no=? and pin=?");
                ps.setLong(1, sender_Acc);
                ps.setString(2, pin);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    double c_balance = rs.getDouble("balance");
                    if (amount <= c_balance) {
                        String debit_query = "UPDATE accounts SET balance = balance - ? WHERE acc_no = ?";
                        String credit_query = "UPDATE accounts SET balance = balance + ? WHERE acc_no = ?";

                        PreparedStatement cps = con.prepareStatement(credit_query);
                        PreparedStatement dps = con.prepareStatement(debit_query);

                        cps.setDouble(1, amount);
                        cps.setLong(2, R_accNo);
                        dps.setDouble(1, amount);
                        dps.setLong(2, sender_Acc);
                        int ar1 = dps.executeUpdate();
                        int ar2 = cps.executeUpdate();
                        if (ar1 > 0 && ar2 > 0) {
                            System.out.println("Transaction Succesful");
                            System.out.println("Rs." + amount + "Transferred Succesfully");
                            con.commit();
                            con.setAutoCommit(true);
                            return;
                        } else {
                            System.out.println("Transaction Failed");
                            con.rollback();
                            con.setAutoCommit(true);
                        }

                    } else {
                        System.out.println("insufficent balance");
                    }
                } else {
                    System.out.println("Invalid pin");
                }
            } else {
                System.out.println("Invalid Account no");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void getBalance(long accountNumber) {

        sc.nextLine();
        System.out.println("Enter Security Pin :");
        String pin = sc.nextLine();
        try {
            PreparedStatement ps = con.prepareStatement("select *from accounts where acc_no =? and pin =?");
            ps.setString(2, pin);
            ps.setLong(1, accountNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                double balance = rs.getDouble("balance");
                System.out.println("Balance :" + balance);

            } else {
                System.out.println("wrong pin");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}
