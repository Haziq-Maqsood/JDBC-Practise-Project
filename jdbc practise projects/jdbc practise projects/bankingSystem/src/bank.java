import java.util.ArrayList;
import java.util.Scanner;

class bank {
    private double hi = (Math.random());
    private int h=(int )(hi*1000);
    private String Name;
    private double AccNum = h;
    private String Password;
    private double Amount = 0;
    private long CNIC;


    public bank(String name, String password, long cNIC) {
        Name = name;
        Password = password;
        CNIC = cNIC;
        double a = Math.random() * 10000;
        AccNum = a;
        Amount = 0;

    }

    public bank() {
    }

    public bank(String name, double accNum, String password, double amount, long cNIC) {
        Name = name;
        AccNum = accNum;
        Password = password;
        Amount = amount;
        CNIC = cNIC;

    }

    @Override
    public String toString() {
        return "\n \nCustomer [Name=" + Name + ", AccNum=" + AccNum + ", Password=" + Password + ", Amount=" + Amount
                + ", CNIC=" + CNIC + "]";

    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public double getAccNum() {
        return AccNum;
    }

    public void setAccNum(double accNum) {
        AccNum = accNum;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public double getAmount() {
        return Amount;
    }

    public void setAmount(double amount) {
        Amount = amount;
    }

    public long getCNIC() {
        return CNIC;
    }

    public void setCNIC(long cNIC) {
        CNIC = cNIC;
    }


}


