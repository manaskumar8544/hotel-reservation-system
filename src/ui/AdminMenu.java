package ui;

import api.AdminResource;
import model.IRoom;
import model.Room;
import model.RoomType;

import java.util.*;

public class AdminMenu {

    private static final AdminResource adminResource = new AdminResource();
    private static final Scanner scanner = new Scanner(System.in);

    public static void start() {

        boolean keepRunning = true;

        while (keepRunning) {

            System.out.println("\nAdmin Menu");
            System.out.println("1. See all Customers");
            System.out.println("2. See all Rooms");
            System.out.println("3. See all Reservations");
            System.out.println("4. Add a Room");
            System.out.println("5. Back to Main Menu");

            try {

                int selection = Integer.parseInt(scanner.nextLine());

                switch (selection) {

                    case 1:
                        adminResource.getAllCustomers().forEach(System.out::println);
                        break;

                    case 2:
                        adminResource.getAllRooms().forEach(System.out::println);
                        break;

                    case 3:
                        adminResource.displayAllReservations();
                        break;

                    case 4:
                        addRoom();
                        break;

                    case 5:
                        keepRunning = false;
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } catch (Exception e) {
                System.out.println("Invalid input.");
            }
        }
    }

    private static void addRoom() {

        List<IRoom> rooms = new ArrayList<>();

        while (true) {

            try {

                System.out.println("Enter room number:");
                String roomNumber = scanner.nextLine();

                System.out.println("Enter price:");
                double price = Double.parseDouble(scanner.nextLine());

                System.out.println("Enter room type (1 for SINGLE, 2 for DOUBLE):");
                int type = Integer.parseInt(scanner.nextLine());

                RoomType roomType = (type == 1) ? RoomType.SINGLE : RoomType.DOUBLE;

                IRoom room;

                if (price == 0) {
                    room = new model.FreeRoom(roomNumber, roomType);
                } else {
                    room = new Room(roomNumber, price, roomType);
                }

                rooms.add(room);

                System.out.println("Add another room? (y/n)");
                String answer = scanner.nextLine();

                if (!answer.equalsIgnoreCase("y")) {
                    break;
                }

            } catch (Exception e) {
                System.out.println("Invalid input.");
            }
        }

        adminResource.addRoom(rooms);

        System.out.println("Rooms added successfully.");
    }
}