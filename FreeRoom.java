package model;

public class FreeRoom extends Room {
    /**
     * Constructor for a FreeRoom.
     * It calls the parent constructor, setting the price to 0.0.
     *
     * @param roomNumber The room's number.
     * @param roomType   The type of room (SINGLE or DOUBLE).
     */
    public FreeRoom(String roomNumber, RoomType roomType) {
        // Calls the super (Room) constructor, hardcoding the price to 0.0
        super(roomNumber, 0.0, roomType);
    }

    /**
     * Overrides toString to specify that the room is free.
     */
    @Override
    public String toString() {
        return "FREE Room " + getRoomNumber() +
                " | Type: " + getRoomType() +
                " | Price: $0.00";
    }
}
