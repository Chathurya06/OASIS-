package com.reservation;

import java.util.HashMap;
import java.util.Scanner;

public class Cancellation {
    private Scanner sc = new Scanner(System.in);

    // Cancel a booking
    public void cancelTicket(String pnr, HashMap<String, String> bookings) {
        if (!bookings.containsKey(pnr)) {
            System.out.println("Invalid PNR! No booking found.");
            return;
        }

        System.out.println("Booking Details: " + bookings.get(pnr));
        System.out.print("Are you sure you want to cancel this booking? (Y/N): ");
        String confirmation = sc.nextLine();

        if (confirmation.equalsIgnoreCase("Y")) {
            bookings.remove(pnr);
            System.out.println("Ticket cancelled successfully for PNR: " + pnr);
        } else {
            System.out.println("Cancellation aborted.");
        }
    }
}
