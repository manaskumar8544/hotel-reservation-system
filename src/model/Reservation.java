package model;

import java.util.Date;

/**
 * Represents a reservation made by a customer.
 * A reservation contains the customer, the reserved room,
 * and the check-in / check-out dates.
 */
public class Reservation {

    // Customer who made the reservation
    private final Customer customer;

    // Room that is reserved
    private final IRoom room;

    // Reservation check-in date
    private final Date checkInDate;

    // Reservation check-out date
    private final Date checkOutDate;

    /**
     * Constructor to create a reservation.
     */
    public Reservation(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    // Returns the customer
    public Customer getCustomer() {
        return customer;
    }

    // Returns the reserved room
    public IRoom getRoom() {
        return room;
    }

    // Returns check-in date
    public Date getCheckInDate() {
        return checkInDate;
    }

    // Returns check-out date
    public Date getCheckOutDate() {
        return checkOutDate;
    }

    /**
     * Returns readable reservation information.
     */
    @Override
    public String toString() {
        return "Reservation Details:\n" +
                customer +
                "\nRoom: " + room +
                "\nCheck-in Date: " + checkInDate +
                "\nCheck-out Date: " + checkOutDate;
    }
}