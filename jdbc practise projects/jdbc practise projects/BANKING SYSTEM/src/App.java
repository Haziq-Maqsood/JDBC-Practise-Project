import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        String url = "jdbc:mysql://localhost:3306/bankingSystem";
        String username = "root";
        String password = "haxiq889";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded");
        } catch (ClassNotFoundException e) {
           e.printStackTrace();
        }

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("connected to database");
            Scanner sc = new Scanner(System.in);
            user use = new user(con, sc);
            AcoountsManager am = new AcoountsManager(con, sc);
            Accounts a = new Accounts(con, sc);

            String email;
            long accountNumber;
            while (true) {
                System.out.println("***WELCOME TO BANKING SYSTEM***\n");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.println("Enter Your Choice :");
                int c = sc.nextInt();
                switch (c) {
                    case 1:
                        use.register();
                        Thread.sleep(500);
                        break;
                    case 2:
                        email = use.login();
                        if (email != null) {
                            System.out.println("\n Logged in !\n");
                            if (!a.account_exist(email)) {
                                System.out.println();
                                System.out.println("1. open a new bank account");
                                System.out.println("2. exit");
                                if (sc.nextInt() == 1) {
                                    accountNumber = a.open_account(email);
                                    System.out.println("Account created Succesfully");
                                    System.out.println("Your Account Number is :" + accountNumber);
                                    Thread.sleep(500);

                                } else {
                                    break;
                                }
                            }
                            accountNumber = a.getAccount_number(email);
                            int c2 = 0;
                            while (c2 != 5) {
                                System.out.println("1. Debit money");
                                System.out.println("2. credit money");
                                System.out.println("3. Transfer money");
                                System.out.println("4. Check Balance");
                                System.out.println("5. log out");
                                System.out.println("Enter your choice :");
                                c2 = sc.nextInt();
                                switch (c2) {
                                    case 1:
                                        am.debit_money(accountNumber);
                                        Thread.sleep(300);
                                        break;
                                    case 2:
                                        am.debit_money(accountNumber);
                                        Thread.sleep(300);
                                        break;
                                    case 3:
                                        am.transfer_money(accountNumber);
                                        Thread.sleep(300);
                                        break;
                                    case 4:
                                        am.getBalance(accountNumber);
                                        Thread.sleep(300);
                                        break;
                                    case 5:

                                        break;

                                    default:
                                        System.out.println("invalid choice");
                                        break;
                                }

                            }

                        } else {
                            System.out.println("Incorrect Email or Password");
                        }
                    case 3:
                        System.out.println("THANK YOU FOR USING BANKING SYSTEM");

                        char[] d = { 'E', 'x', 'i', 't', 'i', 'n', 'g', ' ', 'B', 'a', 'n', 'k', 'i', 'n', 'g', ' ',
                                'S', 'y', 's', 't', 'e', 'm', '.', '.', '.' };
                        for (int j = 0; j < d.length; j++) {
                            System.out.print(d[j]);
                            Thread.sleep(250);
                        }

                        return;
                    default:
                        System.out.println("enter valid choice");
                        break;
                }

            }

        } catch (SQLException | InterruptedException e) {

            System.out.println(e.getMessage());

        }
    }

}
