package model;

/**
 * Represents a free room in the hotel.
 * A FreeRoom is a special type of Room where the price is always 0.
 */
public class FreeRoom extends Room {

    /**
     * Constructor for creating a FreeRoom.
     * Price is automatically set to 0.
     */
    public FreeRoom(String roomNumber, RoomType roomType) {
        super(roomNumber, 0.0, roomType);
    }

    /**
     * Returns readable information about the free room.
     */
    @Override
    public String toString() {
        return "Free Room number: " + getRoomNumber() +
                " Type: " + getRoomType() +
                " Price: FREE";
    }
}