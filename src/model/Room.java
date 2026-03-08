package model;

/**
 * Represents a hotel room in the reservation system.
 * This class implements the IRoom interface and provides
 * the basic room information such as number, price and type.
 */
public class Room implements IRoom {

    // Unique room number
    private final String roomNumber;

    // Price per night
    private final Double price;

    // Type of room (SINGLE or DOUBLE)
    private final RoomType roomType;

    /**
     * Constructor to create a Room object.
     */
    public Room(String roomNumber, Double price, RoomType roomType) {
        this.roomNumber = roomNumber;
        this.price = price;
        this.roomType = roomType;
    }

    // Returns the room number
    @Override
    public String getRoomNumber() {
        return roomNumber;
    }

    // Returns the price per night
    @Override
    public Double getRoomPrice() {
        return price;
    }

    // Returns the room type
    @Override
    public RoomType getRoomType() {
        return roomType;
    }

    // Checks if the room is free (price = 0)
    @Override
    public boolean isFree() {
        return price == 0;
    }

    // Returns readable room information
    @Override
    public String toString() {
        return "Room number: " + roomNumber +
                " Price: $" + price +
                " Type: " + roomType;
    }
}