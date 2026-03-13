package travellingAgency.App;

import java.sql.*;
import java.util.Calendar;
import java.util.Random;
import java.util.Scanner;



public class Reservation {
    Connection con;
    Scanner sc;
    dataHolder dh;

    public Reservation(dataHolder dh, Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
        this.dh = dh;
    }

    public void routeTravel() {
        System.out.print("Departure City : ");
        dh.setDeparture(sc.nextLine());
        System.out.print("Destination City : ");
        dh.setDestination(sc.nextLine());
        route r = new route(sc, dh, con);
        r.selectedRoute();

    }

    public boolean seatIsBooked() {
        try {
            String query = "select seat_no from Reservation where route_name=? and vehicle_type=? and reservation_date=? and reservation_time=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, dh.getRoute_name());
            ps.setString(2, dh.getVehicleType());
            Calendar cal = dh.getDate();
            java.sql.Date sqlDate = new java.sql.Date(cal.getTimeInMillis());
            ps.setDate(3, sqlDate);
            ps.setTime(4, dh.getTime());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int bookesSeats = rs.getInt("seat_no");
                if (bookesSeats == dh.getSeatNo()) {
                    return false;
                } else {
                    return true;
                }
            } else {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void done() {
        try {
            String query = "INSERT INTO Reservation (reservation_date, reservation_time, route_name,vehicle_type, customer_id, customer_name, customer_phone, customer_mail,fare, seat_no) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            Calendar cal = dh.getDate();
            java.sql.Date sqlDate = new java.sql.Date(cal.getTimeInMillis());
            ps.setDate(1, sqlDate);
            ps.setTime(2, dh.getTime());
            ps.setString(3, dh.getRoute_name());
            ps.setString(4, dh.getVehicleType());
            ps.setInt(5, dh.getC_id());
            ps.setString(6, dh.getC_name());
            ps.setString(7, dh.getC_phone());
            ps.setString(8, dh.getC_mail());
            vehicle v = new vehicle(dh, sc, con);
            v.vehicleFare();
            ps.setDouble(9, dh.getVehicleFare());
            System.out.print("Enter the seat Number : ");
           dh.setSeatNo(sc.nextInt());
            v.availSeats();
            ps.setInt(10, dh.getSeatNo());
            int re = ps.executeUpdate();
            if (re > 0) {
                System.out.println("Reservation succesfull");
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT LAST_INSERT_ID()");
                if (rs.next()) {
                    dh.setR_id(rs.getInt(1));
                }
                showReservation();
                a2();
            } else {
                System.out.println("There was problem in booking your seat please try again");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
public  void a2(){
        while (true){
            System.out.println("1. Book a new Ticket");
            System.out.println("2. Go Back");
            System.out.println("3. Exit");
            System.out.print("Your Choice : ");
            switch (sc.nextInt()){
                case 1:
                    sc.nextLine();
                    routeTravel();
                    break;
                case 2:
                    Interface();
                    break;
                case 3:
                    App a=new App();
                    a.exit();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
}
    public void showReservation() {
        String date = "00:00:00";
        String time="00:00:00";
        try {
            PreparedStatement ps = con.prepareStatement("Select reservation_date , reservation_time from reservation where reservation_id=?");
            ps.setInt(1, dh.getR_id());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                date = rs.getDate("reservation_date").toString();
                time = rs.getTime("reservation_time").toString();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        String email = dh.getC_mail();
        if (email.length() > 15) {
            email = email.substring(0, 16) + "...";
        }
        Random random = new Random();
        int rand = 1000 + random.nextInt(9000);
        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                   HM TRAVELS - RESERVATION SLIP              |");
        System.out.println("+--------------------------------------------------------------+");
        System.out.printf("| Booking Reference: %-41d |\n", dh.getR_id());
        System.out.printf("| Date: %-31s Status: CONFIRMED      |\n", date);
        System.out.println("+---------------------------+----------------------------------+");
        System.out.println("| PASSENGERS DETAILS        | TRAVEL DETAILS                   |");
        System.out.println("|---------------------------+----------------------------------|");
        System.out.printf("| Name:   %-17s | Route:   %-23s |\n", dh.getC_name(), dh.getRoute_name());
        System.out.printf("| Contact: %-16s | Destination:   %-17s |\n", dh.getC_phone(), dh.getDestination());
        System.out.printf("| Email:%-19s | Departure:      %-16s |\n", email, dh.getDeparture());
        System.out.printf("| Gender:    %-14s | Route Time:     %-16s |\n", dh.getGender(),time);
        System.out.println("+---------------------------+----------------------------------+");
        System.out.println("| PAYMENT SUMMARY           | VEHICLE INFORMATION              |");
        System.out.println("|---------------------------+----------------------------------|");
        System.out.printf("| Travel Cost: $ %-10s | Vehicle type:    %-15s |\n",
                String.format("%.2f", dh.getVehicleFare()), dh.getVehicleType());
        System.out.printf("| Taxes/Fees: $00           | Driver Name: %-20s|\n", dh.getVehicleDriver());
        System.out.printf("| Discount: -$00            | Seat number:     %-16d|\n", dh.getSeatNo());
        System.out.printf("| Total Paid: $   %-9s | Vehicle Number:  %-16s|\n",
                String.format("%.2f", dh.getVehicleFare()), dh.getVehicleNumber());
        System.out.printf("| Paid via: Visa ****%4d   | Vehicle Name:    %-16s|\n",rand,dh.getVehicleName());
        System.out.println("+---------------------------+----------------------------------+");
        System.out.println("| IMPORTANT NOTES:                                             |");
        System.out.println("| - Present this slip + ID at check-in                         |");
        System.out.println("| - Free cancellation until 05-AUG-2024                        |");
        System.out.println("| - E-ticket will be emailed 72h pre-departure                 |");
        System.out.println("|                                                              |");
        System.out.println("| [HM Travels Stamp]                   [Agent Signature]       |");
        System.out.println("|                                                              |");
        System.out.println("| Contact:reservations@hmtravels.com | 24/7 Support:800-HM-TRVL|");
        System.out.println("+--------------------------------------------------------------+");
    }

    public void Interface() {
        App a = new App();
        while (true) {
            System.out.println("1.  Book a new Ticket");
            System.out.println("2.  Show your booked seats");
            System.out.println("3.  Exit");
            switch (sc.nextInt()) {
                case 1:
                    routeTravel();
                    break;
                case 2:
                    System.out.println("booked seats");
                    while (true) {
                        totalReserve();
                        System.out.println("1.  Cancel a seat");
                        System.out.println("2.  Book a new Ticket");
                        System.out.println("3.  Exit");
                        switch (sc.nextInt()) {
                            case 1:
                                cancelSeat();
                                break;
                            case 2:
                                sc.nextLine();
                                routeTravel();
                            case 3:
                                a.exit();
                            default:
                                System.out.println("Invalid Choice");
                        }
                    }
                case 3:
                    a.exit();
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    private void cancelSeat() {
        System.out.println("Seat Cancellation : ");
        totalReserve();
        try {
            String query = "delete from reservation where reservation_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, validation());
            int re = ps.executeUpdate();
            if (re > 0) {
                System.out.println("Reservation will be Cancelled in a few momments....");
                Thread.sleep(10000);
                System.out.println("Reservation was cancelled");
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    public int validation() {
        int id = 0;
        boolean t = true;
        while (t) {
            System.out.print("Enter Refrence id to cancel Reservation : ");
            id = sc.nextInt();
            try {
                String sql = "Select customer_id from reservation where reservation_id=?";
                PreparedStatement ps1 = con.prepareStatement(sql);
                ps1.setInt(1, id);
                ResultSet rs = ps1.executeQuery();
                boolean a = true;
                while (rs.next()) {
                    a = false;
                    int cid = rs.getInt("customer_id");
                    if (cid == dh.getC_id()) {
                        t = false;
                        return id;
                    } else {
                        System.out.println("return false");
                        System.out.println("Please enter a valid Refrence id");
                    }
                }
                if (a) {
                    System.out.println("Please enter a valid Refrence id");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return id;
    }

    public void totalReserve() {
        System.out.println("All Your Booked Seats : ");
        int h=1;
        try {
            PreparedStatement Rps = con.prepareStatement("Select *from Reservation where customer_id=?");
            Rps.setInt(1, dh.getC_id());
            ResultSet RRs = Rps.executeQuery();
            while (RRs.next()) {
                // <-----------------------------Reservation------------------------------->
                dh.setR_id(RRs.getInt("reservation_id"));
                dh.setVehicleType(RRs.getString("vehicle_type"));//vehicle
                String date = RRs.getDate("reservation_date").toString();
                dh.setSeatNo(RRs.getInt("seat_no"));
                dh.setVehicleFare(RRs.getDouble("fare"));//reservations
                dh.setRoute_name(RRs.getString("route_name"));
// <-----------------------------customer------------------------------->
                PreparedStatement cps = con.prepareStatement("Select * from customer Where customer_id=?");
                cps.setInt(1, dh.getC_id());
                ResultSet crs = cps.executeQuery();
                while (crs.next()) {
                    dh.setC_name(crs.getString("name"));//customer
                    dh.setC_phone(crs.getString("phone"));//customer
                    dh.setGender(crs.getString("gender"));//customer

                }
// <-----------------------------route------------------------------->
                PreparedStatement rps = con.prepareStatement("Select *from route where route_name=? ");
                rps.setString(1, dh.getRoute_name());
                ResultSet rrs = rps.executeQuery();
                while (rrs.next()) {
                    dh.setRoute_id(rrs.getInt("route_id"));
                    dh.setRoute_name(rrs.getString("route_name"));//route
                    dh.setDestination(rrs.getString("route_destination"));//rute
                    dh.setDeparture(rrs.getString("route_starting"));//route

                }
                // <-----------------------------vehicle------------------------------->
                PreparedStatement vps = con.prepareStatement("Select *from vehicle where route_name=? and vehicle_type=?");
                vps.setString(1, dh.getRoute_name());
                vps.setString(2, dh.getVehicleType());
                ResultSet vrs = vps.executeQuery();
                while (vrs.next()) {
                    dh.setVehicleDriver(vrs.getString("vehicle_driver"));//vehicle
                    dh.setVehicleName(vrs.getString("vehicle_name"));//vehicle
                    dh.setVehicleNumber(vrs.getString("vehicle_no"));//vehicle
                }
                System.out.println(h+".) \n\n\n\n\n ");
                h++;
                showReservation();
                Thread.sleep(1000);
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
