package api;

import model.Customer;
import model.IRoom;
import service.CustomerService;
import service.ReservationService;

import java.util.Collection;
import java.util.List;

/**
 * This class acts as an API layer for admin operations.
 * Admin can view customers, rooms and reservations,
 * and also add rooms to the system.
 */
public class AdminResource {

    // Singleton service references
    private static final CustomerService customerService = CustomerService.getInstance();
    private static final ReservationService reservationService = ReservationService.getInstance();

    /**
     * Returns all customers in the system.
     */
    public Collection<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    /**
     * Returns all rooms in the system.
     */
    public Collection<IRoom> getAllRooms() {
        return reservationService.getAllRooms();
    }

    /**
     * Displays all reservations in the system.
     */
    public void displayAllReservations() {
        reservationService.printAllReservation();
    }

    /**
     * Adds new rooms to the system.
     */
    public void addRoom(List<IRoom> rooms) {

        for (IRoom room : rooms) {
            reservationService.addRoom(room);
        }
    }
}