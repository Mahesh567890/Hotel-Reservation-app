package model;

import java.time.LocalDate;

/**
 * Class to model a Reservation.
 * It links a customer, a room, and a date range.
 */
public class Reservation {

    // Per the rubric, fields are private and final
    private final Customer customer;
    private final IRoom room;
    private final LocalDate checkInDate;
    private final LocalDate checkOutDate;

    /**
     * Constructor for the Reservation class.
     *
     * @param customer     The customer making the reservation.
     * @param room         The room being reserved.
     * @param checkInDate  The check-in date.
     * @param checkOutDate The check-out date.
     */
    public Reservation(Customer customer, IRoom room, LocalDate checkInDate, LocalDate checkOutDate) {
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    // --- Public Getters ---

    public Customer getCustomer() {
        return customer;
    }

    public IRoom getRoom() {
        return room;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    /**
     * Provides a clear string representation of the reservation.
     */
    @Override
    public String toString() {
        return "Reservation Details:\n" +
                "  Customer: " + customer.getFirstName() + " " + customer.getLastName() + "\n" +
                "  Room: " + room.getRoomNumber() + " - " + room.getRoomType() + " Bed\n" +
                "  Price: $" + String.format("%.2f", room.getRoomPrice()) + " per night\n" +
                "  Check-In: " + checkInDate + "\n" +
                "  Check-Out: " + checkOutDate;
    }
}
