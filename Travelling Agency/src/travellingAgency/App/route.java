package travellingAgency.App;

import java.sql.*;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;


public class route {
    private Scanner sc;
    private dataHolder dh;
    private Connection con;

    public route(Scanner sc, dataHolder dh, Connection con) {
        this.con = con;
        this.dh = dh;
        this.sc = sc;
    }

    public void show(Connection con) {
        try {
            String query = "Select *from route where route_starting=? and route_destination=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, dh.getDeparture());
            ps.setString(2, dh.getDestination());
            ResultSet rs = ps.executeQuery();
            int re = 0;
            System.out.println("+------+---------------+---------------+---------------+------------+--------+");
            System.out.println("| R-id |  R-Name       | Destination   | Departure     | Route Time | Fare   |");
            System.out.println("+------+---------------+---------------+---------------+------------+--------+");
            while (rs.next()) {
                re = 1;
                int R_id = rs.getInt("route_id");
                String R_name = rs.getNString("route_name");
                dh.setRoute_name(R_name);
                String R_time = rs.getTime("route_time").toString();
                Double R_fare = rs.getDouble("route_fare");
                dh.setFare(R_fare);
                System.out.printf("|%6d|%15s|%15s|%15s|%12s|%-8.2f|", R_id, R_name, dh.getDestination(), dh.getDeparture(), R_time, R_fare);
                System.out.println("+------+---------------+---------------+---------------+------------+--------+");
            }
            if (re == 0) {
                System.out.println("Sorry we do not have any service available on this route");
                Reservation r = new Reservation(dh, con, sc);
                r.routeTravel();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getdate() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        dateFormat.setLenient(false); // Strict date validation
        Calendar today = Calendar.getInstance();
        Calendar userDate = Calendar.getInstance();
        boolean validDate = false;
//    System.out.println("Today's date: " + dateFormat.format(today.getTime()));
        while (!validDate) {
            System.out.print("Enter a future date (dd/MM/yyyy): ");
            String dateString = sc.nextLine();
            try {
                Date parsedDate = dateFormat.parse(dateString);
                userDate.setTime(parsedDate);
                if (userDate.before(today)) {
                    System.out.println("This date has already passed. Please enter a future date.");
                } else {
                    validDate = true;
//                System.out.println("Valid future date entered: " + dateFormat.format(userDate.getTime()));
                    dh.setDate(userDate);
                }
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use dd/MM/yyyy format.");
            }
        }
    }

    public void selectedRoute() {
        try {
            Reservation r = new Reservation(dh, con, sc);
            getdate();
            show(con);
            String query = "Select route_time from route where route_id=? ";
            System.out.println("Select Route-Id from above : ");
            dh.setRoute_id(sc.nextInt());
            System.out.println(dh.getRoute_id());
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, dh.getRoute_id());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Time time = rs.getTime("route_time");
                dh.setTime(time);
            }
            vehicle v = new vehicle(dh, sc, con);
            v.typesOfVehicles();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
