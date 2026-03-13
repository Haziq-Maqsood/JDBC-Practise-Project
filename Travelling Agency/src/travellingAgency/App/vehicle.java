package travellingAgency.App;

import java.sql.*;
import java.util.Scanner;

public class vehicle {
    dataHolder dh;
    Scanner sc;
    Connection con;

    public vehicle(dataHolder dh, Scanner sc, Connection con) {
        this.con = con;
        this.sc = sc;
        this.dh = dh;
    }

    public void typesOfVehicles() {
        while (true) {
            System.out.println("Types Of vehicle : ");
            System.out.println("1. AEROPLANE");
            System.out.println("2. BUS");
            System.out.println("3. CAR");
            System.out.print("Enter your choice : ");
            switch (sc.nextInt()) {
                case 1:
                    dh.setVehicleType("AEROPLANE");
                    selectedVehicle();
                    break;
                case 2:
                    dh.setVehicleType("BUS");
                    selectedVehicle();
                    break;
                case 3:
                    dh.setVehicleType("CAR");
                    selectedVehicle();
                    break;
                default:
                    System.out.println("invalid choice");
            }
        }
    }

    public void selectedVehicle() {
        try {
            String query = "Select *from Vehicle where vehicle_type=? and route_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, dh.getVehicleType());
            ps.setInt(2, dh.getRoute_id());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                dh.setVehicleId(rs.getInt("vehicle_id"));
                dh.setVehicleCapacity(rs.getInt("vehicle_capacity"));
                dh.setSeatsBooked(rs.getInt("seats_booked"));
                dh.setSeatsAvailable(rs.getInt("seats_available"));
                dh.setVehicleName(rs.getNString("vehicle_name"));
                dh.setVehicleNumber(rs.getNString("vehicle_no"));
                dh.setVehicleDriver(rs.getNString("vehicle_driver"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        Reservation r = new Reservation(dh, con, sc);
        r.done();
    }

    public void vehicleFare() {
        try {
            String query = "Select route_fare from route where route_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, dh.getRoute_id());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                dh.setFare(rs.getDouble("route_fare"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        if (dh.getVehicleType().equals("AEROPLANE")) {
            dh.setVehicleFare(dh.getFare() * 70);
        } else if (dh.getVehicleType().equals("CAR")) {
            dh.setVehicleFare(dh.getFare() * 12);
        } else {
            dh.setVehicleFare(dh.getFare() * 1);
        }
    }

    public void availSeats() {
        Reservation r = new Reservation(dh, con, sc);
        boolean counter = true;
        while (counter) {
            if (dh.getSeatNo() > 0 && dh.getSeatNo() <= dh.getVehicleCapacity()) {
                if (r.seatIsBooked()) {
                    System.out.println(r.seatIsBooked());
                    counter = false;
                } else {
                    System.out.println("Sorry the seat is booked");
                    System.out.print("Please enter another Seat No: ");
                    dh.setSeatNo(sc.nextInt());
                }
            } else {
                System.out.println("Please eneter Seat Number between 00 to " + dh.getVehicleCapacity());
                System.out.println("Please enter seat no between vehicle capacity!!!");
                dh.setSeatNo(sc.nextInt());
            }
        }
    }
}

