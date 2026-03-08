package ui;

import api.AdminResource;
import api.HotelResource;
import model.IRoom;
import model.Room;
import model.RoomType;

import java.util.*;

public class MainMenu {

    private static final HotelResource hotelResource = new HotelResource();
    private static final AdminResource adminResource = new AdminResource();
    private static final Scanner scanner = new Scanner(System.in);

    public static void start() {

        boolean keepRunning = true;

        while (keepRunning) {

            System.out.println("\nMain Menu");
            System.out.println("1. Find and reserve a room");
            System.out.println("2. See my reservations");
            System.out.println("3. Create an account");
            System.out.println("4. Admin");
            System.out.println("5. Exit");

            try {

                int selection = Integer.parseInt(scanner.nextLine());

                switch (selection) {

                    case 1:
                        findAndReserveRoom();
                        break;

                    case 2:
                        seeReservations();
                        break;

                    case 3:
                        createAccount();
                        break;

                    case 4:
                        AdminMenu.start();
                        break;

                    case 5:
                        keepRunning = false;
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } catch (Exception e) {
                System.out.println("Invalid input.");
            }
        }
    }

    private static void createAccount() {

        System.out.println("Enter Email:");
        String email = scanner.nextLine();

        System.out.println("First Name:");
        String firstName = scanner.nextLine();

        System.out.println("Last Name:");
        String lastName = scanner.nextLine();

        try {
            hotelResource.createACustomer(email, firstName, lastName);
            System.out.println("Account created successfully.");
        } catch (Exception e) {
            System.out.println("Error creating account.");
        }
    }

    private static void seeReservations() {

        System.out.println("Enter your email:");
        String email = scanner.nextLine();

        Collection reservations = hotelResource.getCustomersReservations(email);

        if (reservations == null || reservations.isEmpty()) {
            System.out.println("No reservations found.");
        } else {
            reservations.forEach(System.out::println);
        }
    }

    private static void findAndReserveRoom() {

        try {

            System.out.println("Enter check-in date (yyyy-mm-dd):");
            Date checkIn = java.sql.Date.valueOf(scanner.nextLine());

            System.out.println("Enter check-out date (yyyy-mm-dd):");
            Date checkOut = java.sql.Date.valueOf(scanner.nextLine());

            Collection<IRoom> rooms = hotelResource.findARoom(checkIn, checkOut);

            if (rooms.isEmpty()) {
                System.out.println("No rooms available.");
                return;
            }

            rooms.forEach(System.out::println);

            System.out.println("Enter room number to reserve:");
            String roomNumber = scanner.nextLine();

            IRoom room = hotelResource.getRoom(roomNumber);

            System.out.println("Enter your email:");
            String email = scanner.nextLine();

            hotelResource.bookARoom(email, room, checkIn, checkOut);

            System.out.println("Reservation successful!");

        } catch (Exception e) {
            System.out.println("Error booking room.");
        }
    }
}