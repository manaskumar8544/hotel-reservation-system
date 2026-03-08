package api;

import model.Customer;
import model.IRoom;
import model.Reservation;
import service.CustomerService;
import service.ReservationService;

import java.util.Collection;
import java.util.Date;

/**
 * This class acts as an API layer between UI and Service layer.
 * It provides hotel-related operations for customers.
 */
public class HotelResource {

    // Singleton service references
    private static final CustomerService customerService = CustomerService.getInstance();
    private static final ReservationService reservationService = ReservationService.getInstance();

    /**
     * Retrieves a customer using email.
     */
    public Customer getCustomer(String email) {
        return customerService.getCustomer(email);
    }

    /**
     * Creates a new customer.
     */
    public void createACustomer(String email, String firstName, String lastName) {
        customerService.addCustomer(email, firstName, lastName);
    }

    /**
     * Retrieves a room using room number.
     */
    public IRoom getRoom(String roomNumber) {
        return reservationService.getARoom(roomNumber);
    }

    /**
     * Books a room for a customer.
     */
    public Reservation bookARoom(String customerEmail, IRoom room, Date checkInDate, Date checkOutDate) {

        Customer customer = customerService.getCustomer(customerEmail);

        if (customer == null) {
            throw new IllegalArgumentException("Customer not found.");
        }

        return reservationService.reserveRoom(customer, room, checkInDate, checkOutDate);
    }

    /**
     * Returns all reservations for a customer.
     */
    public Collection<Reservation> getCustomersReservations(String customerEmail) {

        Customer customer = customerService.getCustomer(customerEmail);

        if (customer == null) {
            return null;
        }

        return reservationService.getCustomersReservation(customer);
    }

    /**
     * Finds available rooms for given dates.
     */
    public Collection<IRoom> findARoom(Date checkIn, Date checkOut) {

        return reservationService.findRooms(checkIn, checkOut);
    }
}