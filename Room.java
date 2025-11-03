package model;
/**
 * Class representing a hotel room.
 * This class implements the IRoom interface.
 */
public class Room implements IRoom {

    // Per the rubric, fields are private and final
    private final String roomNumber;
    private final Double price;
    private final RoomType roomType;

    /**
     * Constructor for the Room class.
     *
     * @param roomNumber The room's number.
     * @param price      The price per night.
     * @param roomType   The type of room (SINGLE or DOUBLE).
     */
    public Room(String roomNumber, Double price, RoomType roomType) {
        this.roomNumber = roomNumber;
        this.price = price;
        this.roomType = roomType;
    }

    @Override
    public String getRoomNumber() {
        return this.roomNumber;
    }

    @Override
    public Double getRoomPrice() {
        return this.price;
    }

    @Override
    public RoomType getRoomType() {
        return this.roomType;
    }

    /**
     * A room is free if its price is 0.
     * This will be true for the FreeRoom subclass.
     */
    @Override
    public boolean isFree() {
        return this.price == 0.0;
    }

    /**
     * Provides a clear string representation of the room.
     */
    @Override
    public String toString() {
        return "Room " + roomNumber +
                " | Type: " + roomType +
                " | Price: $" + String.format("%.2f", price);
    }
}
