package com.reservation;

import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class Reservation {
    private HashMap<String, String> bookings = new HashMap<>();
    private Scanner sc = new Scanner(System.in);
    private Random random = new Random();

    // Make a new reservation
    public void makeReservation(String username) {
        System.out.println("\n===== Make a Reservation =====");
        
        System.out.print("Enter Train Number: ");
        String trainNumber = sc.nextLine();

        System.out.print("Enter Class Type (e.g., Sleeper/AC/General): ");
        String classType = sc.nextLine();

        System.out.print("Enter Date of Journey (DD-MM-YYYY): ");
        String dateOfJourney = sc.nextLine();

        System.out.print("Enter Source Station: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination Station: ");
        String destination = sc.nextLine();

        // Generate random PNR number
        String pnr = "PNR" + (10000 + random.nextInt(90000));

        String bookingDetails = "User: " + username + ", Train: " + trainNumber + ", Class: " + classType +
                ", Date: " + dateOfJourney + ", From: " + source + ", To: " + destination;

        bookings.put(pnr, bookingDetails);

        System.out.println("\nBooking Successful!");
        System.out.println("PNR Number: " + pnr);
        System.out.println("Booking Details: " + bookingDetails);
    }

    // View a reservation using PNR
    public void viewReservation(String pnr) {
        if (bookings.containsKey(pnr)) {
            System.out.println("Booking Found:");
            System.out.println(bookings.get(pnr));
        } else {
            System.out.println("No booking found with PNR: " + pnr);
        }
    }

    // Helper method to give access to bookings in other classes
    public HashMap<String, String> getBookings() {
        return bookings;
    }
}
