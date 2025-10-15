package com.reservation;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserManager userManager = new UserManager();
        CompanyManager companyManager = new CompanyManager();
        Reservation reservation = new Reservation();
        Cancellation cancellation = new Cancellation();
        TrainManager trainManager = new TrainManager();

        while (true) {
            System.out.println("\n===== Welcome to the Online Reservation System =====");
            System.out.println("1. Company");
            System.out.println("2. Client");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int userType = sc.nextInt();
            sc.nextLine();

            if (userType == 1) {
                // COMPANY SECTION
                while (true) {
                    System.out.println("\n--- Company Menu ---");
                    System.out.println("1. Sign Up");
                    System.out.println("2. Login");
                    System.out.println("3. Back to Main Menu");
                    System.out.print("Enter choice: ");
                    int companyChoice = sc.nextInt();
                    sc.nextLine();

                    if (companyChoice == 1) {
                        System.out.print("Enter Company Username: ");
                        String username = sc.nextLine();
                        System.out.print("Create Company Password: ");
                        String password = sc.nextLine();
                        companyManager.signUp(username, password);

                    } else if (companyChoice == 2) {
                        System.out.print("Enter Company Username: ");
                        String username = sc.nextLine();
                        System.out.print("Enter Password: ");
                        String password = sc.nextLine();

                        if (companyManager.login(username, password)) {
                            System.out.println("Login successful! Welcome, " + username);

                            // COMPANY DASHBOARD
                            int dashChoice;
                            do {
                                System.out.println("\n===== Company Dashboard =====");
                                System.out.println("1. Add Train");
                                System.out.println("2. View Trains");
                                System.out.println("3. Logout");
                                System.out.print("Enter choice: ");
                                dashChoice = sc.nextInt();
                                sc.nextLine();

                                switch (dashChoice) {
                                    case 1:
                                        System.out.print("Enter Train Name: ");
                                        String trainName = sc.nextLine();
                                        System.out.print("Enter Train Number: ");
                                        String trainNumber = sc.nextLine();
                                        trainManager.addTrain(trainName, trainNumber);
                                        break;

                                    case 2:
                                        trainManager.viewTrains();
                                        break;

                                    case 3:
                                        System.out.println("Logging out...");
                                        break;

                                    default:
                                        System.out.println("Invalid choice.");
                                }
                            } while (dashChoice != 3);
                        }

                    } else if (companyChoice == 3) {
                        break; // Back to main menu
                    } else {
                        System.out.println("Invalid choice.");
                    }
                }

            } else if (userType == 2) {
                // CLIENT SECTION
                while (true) {
                    System.out.println("\n--- Client Menu ---");
                    System.out.println("1. Sign Up");
                    System.out.println("2. Login");
                    System.out.println("3. Back to Main Menu");
                    System.out.print("Enter choice: ");
                    int clientChoice = sc.nextInt();
                    sc.nextLine();

                    if (clientChoice == 1) {
                        System.out.print("Enter Client Username: ");
                        String username = sc.nextLine();
                        System.out.print("Create Client Password: ");
                        String password = sc.nextLine();
                        userManager.signUp(username, password);

                    } else if (clientChoice == 2) {
                        System.out.print("Enter Username: ");
                        String username = sc.nextLine();
                        System.out.print("Enter Password: ");
                        String password = sc.nextLine();

                        if (userManager.login(username, password)) {
                            System.out.println("Login successful! Welcome, " + username);

                            int clientMenu;
                            do {
                                System.out.println("\n===== Client Menu =====");
                                System.out.println("1. Make a Reservation");
                                System.out.println("2. Cancel Reservation");
                                System.out.println("3. Logout");
                                System.out.print("Enter choice: ");
                                clientMenu = sc.nextInt();
                                sc.nextLine();

                                switch (clientMenu) {
                                    case 1:
                                        reservation.makeReservation(username);
                                        break;

                                    case 2:
                                        System.out.print("Enter PNR Number to Cancel: ");
                                        String pnr = sc.nextLine();
                                        cancellation.cancelTicket(pnr,reservation.getBookings());
                                        break;

                                    case 3:
                                        System.out.println("Logging out...");
                                        break;

                                    default:
                                        System.out.println("Invalid choice.");
                                }
                            } while (clientMenu != 3);
                        }

                    } else if (clientChoice == 3) {
                        break; // Back to main menu
                    } else {
                        System.out.println("Invalid choice.");
                    }
                }

            } else if (userType == 3) {
                System.out.println("Thank you for using the system!");
                break; // Exit program
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}
