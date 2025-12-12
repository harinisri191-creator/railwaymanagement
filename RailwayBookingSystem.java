package railway;

import java.sql.*;
import java.util.Scanner;

public class RailwayBookingSystem {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== RAILWAY TICKET BOOKING SYSTEM =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. View All Tickets");
            System.out.println("3. Update Ticket");
            System.out.println("4. Delete Ticket");
            System.out.println("5. Search Ticket");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: bookTicket(); break;
                case 2: viewTickets(); break;
                case 3: updateTicket(); break;
                case 4: deleteTicket(); break;
                case 5: searchTicket(); break;
                case 6: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ----------------- 1. BOOK TICKET -----------------
    public static void bookTicket() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO tickets(passenger_name, source, destination, travel_date, train_number, seat_no) VALUES(?,?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);

            sc.nextLine();
            System.out.print("Enter Passenger Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Source: ");
            String source = sc.nextLine();

            System.out.print("Enter Destination: ");
            String destination = sc.nextLine();

            System.out.print("Enter Travel Date: ");
            String date = sc.nextLine();

            System.out.print("Enter Train Number: ");
            String train = sc.nextLine();

            System.out.print("Enter Seat Number: ");
            String seat = sc.nextLine();

            pst.setString(1, name);
            pst.setString(2, source);
            pst.setString(3, destination);
            pst.setString(4, date);
            pst.setString(5, train);
            pst.setString(6, seat);

            pst.executeUpdate();

            System.out.println("Ticket Booked Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // ----------------- 2. VIEW ALL TICKETS -----------------
    public static void viewTickets() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM tickets";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n===== ALL TICKETS =====");
            while (rs.next()) {
                System.out.println(
                    "Ticket ID: " + rs.getInt("ticket_id") +
                    " | Name: " + rs.getString("passenger_name") +
                    " | From: " + rs.getString("source") +
                    " | To: " + rs.getString("destination") +
                    " | Date: " + rs.getString("travel_date") +
                    " | Train: " + rs.getString("train_number") +
                    " | Seat: " + rs.getString("seat_no")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // ----------------- 3. UPDATE TICKET -----------------
    public static void updateTicket() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Ticket ID to Update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Destination: ");
            String newDest = sc.nextLine();

            System.out.print("Enter New Travel Date: ");
            String newDate = sc.nextLine();

            String sql = "UPDATE tickets SET destination=?, travel_date=? WHERE ticket_id=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, newDest);
            pst.setString(2, newDate);
            pst.setInt(3, id);

            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Ticket Updated Successfully!");
            else
                System.out.println("Ticket Not Found!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // ----------------- 4. DELETE TICKET -----------------
    public static void deleteTicket() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Ticket ID to Delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM tickets WHERE ticket_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Ticket Deleted Successfully!");
            else
                System.out.println("Ticket Not Found!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // ----------------- 5. SEARCH TICKET -----------------
    public static void searchTicket() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Passenger Name to Search: ");
            sc.nextLine();
            String name = sc.nextLine();

            String sql = "SELECT * FROM tickets WHERE passenger_name LIKE ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "%" + name + "%");

            ResultSet rs = pst.executeQuery();

            System.out.println("\n===== SEARCH RESULTS =====");
            while (rs.next()) {
                System.out.println(
                    "Ticket ID: " + rs.getInt("ticket_id") +
                    " | Name: " + rs.getString("passenger_name") +
                    " | From: " + rs.getString("source") +
                    " | To: " + rs.getString("destination") +
                    " | Date: " + rs.getString("travel_date") +
                    " | Train: " + rs.getString("train_number") +
                    " | Seat: " + rs.getString("seat_no")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
