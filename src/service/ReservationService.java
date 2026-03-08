package service;

import model.*;

import java.util.*;

/**
 * Service class responsible for managing rooms and reservations.
 */
public class ReservationService {

    // Singleton instance
    private static ReservationService instance;

    // Stores rooms (roomNumber -> Room)
    private final Map<String, IRoom> rooms = new HashMap<>();

    // Stores all reservations
    private final List<Reservation> reservations = new ArrayList<>();

    /**
     * Returns the single instance of ReservationService.
     */
    public static ReservationService getInstance() {

        if (instance == null) {
            instance = new ReservationService();
        }

        return instance;
    }

    /**
     * Adds a room to the system.
     */
    public void addRoom(IRoom room) {
        rooms.put(room.getRoomNumber(), room);
    }

    /**
     * Retrieves a room using room number.
     */
    public IRoom getARoom(String roomId) {
        return rooms.get(roomId);
    }

    /**
     * Returns all rooms in the system.
     */
    public Collection<IRoom> getAllRooms() {
        return rooms.values();
    }

    /**
     * Reserves a room for a customer.
     */
    public Reservation reserveRoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {

        for (Reservation reservation : reservations) {

            if (reservation.getRoom().equals(room)
                    && reservation.getCheckInDate().before(checkOutDate)
                    && reservation.getCheckOutDate().after(checkInDate)) {

                throw new IllegalArgumentException("Room is already booked for the selected dates.");
            }
        }

        Reservation newReservation = new Reservation(customer, room, checkInDate, checkOutDate);
        reservations.add(newReservation);

        return newReservation;
    }

    /**
     * Finds available rooms for a given date range.
     */
    public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {

        List<IRoom> availableRooms = new ArrayList<>(rooms.values());

        for (Reservation reservation : reservations) {

            if (reservation.getCheckInDate().before(checkOutDate)
                    && reservation.getCheckOutDate().after(checkInDate)) {

                availableRooms.remove(reservation.getRoom());
            }
        }

        return availableRooms;
    }

    /**
     * Returns reservations made by a customer.
     */
    public Collection<Reservation> getCustomersReservation(Customer customer) {

        List<Reservation> customerReservations = new ArrayList<>();

        for (Reservation reservation : reservations) {

            if (reservation.getCustomer().equals(customer)) {
                customerReservations.add(reservation);
            }
        }

        return customerReservations;
    }

    /**
     * Prints all reservations in the system.
     */
    public void printAllReservation() {

        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
    }
}