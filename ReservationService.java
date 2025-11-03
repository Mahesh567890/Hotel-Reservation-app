package service;


import model.Customer;
import model.IRoom;
import model.Reservation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service class for all reservation-related operations.
 * Per the task list, this also manages the list of all rooms.
 * This class is a Singleton.
 */
public class ReservationService {

    // 1. Static reference for the singleton instance
    private static final ReservationService INSTANCE = new ReservationService();

    // 2. Collections to store data (as required by task list)
    // A map of all rooms in the hotel, keyed by room number
    private final Map<String, IRoom> allRooms = new HashMap<>();
    
    // A list of all reservations
    private final List<Reservation> allReservations = new ArrayList<>();

    // 3. Private constructor
    private ReservationService() {}

    // 4. Public method to get the single static instance
    public static ReservationService getInstance() {
        return INSTANCE;
    }

    /**
     * Adds a room to the collection of all rooms.
     *
     * @param room The room object to add (can be Room or FreeRoom).
     */
    public void addRoom(IRoom room) {
        allRooms.put(room.getRoomNumber(), room);
    }

    /**
     * Retrieves a room by its room number.
     *
     * @param roomId The number of the room to find.
     * @return The IRoom object, or null if not found.
     */
    public IRoom getARoom(String roomId) {
        return allRooms.get(roomId);
    }

    /**
     * Creates and stores a new reservation.
     *
     * @param customer     The customer making the booking.
     * @param room         The room being booked.
     * @param checkInDate  The check-in date.
     * @param checkOutDate The check-out date.
     * @return The created Reservation object.
     */
    public Reservation reserveARoom(Customer customer, IRoom room, 
                                    LocalDate checkInDate, LocalDate checkOutDate) {
        Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate);
        allReservations.add(reservation);
        return reservation;
    }

    /**
     * Finds all rooms available for a given date range.
     *
     * @param checkInDate  Desired check-in date.
     * @param checkOutDate Desired check-out date.
     * @return A Collection of all available rooms.
     */
    public Collection<IRoom> findRooms(LocalDate checkInDate, LocalDate checkOutDate) {
        // 1. Find all rooms that are *booked* during this time
        List<IRoom> bookedRooms = new ArrayList<>();
        for (Reservation reservation : allReservations) {
            // Check for date overlap
            if (isDateRangeOverlap(reservation.getCheckInDate(), reservation.getCheckOutDate(), 
                                    checkInDate, checkOutDate)) {
                bookedRooms.add(reservation.getRoom());
            }
        }

        // 2. Return all rooms that are *not* in the booked list
        // We use Java Streams to filter this quickly
        return allRooms.values().stream()
                .filter(room -> !bookedRooms.contains(room))
                .collect(Collectors.toList());
    }

    /**
     * Helper method to check if two date ranges overlap.
     * Overlap = (Start1 < End2) and (Start2 < End1)
     */
    private boolean isDateRangeOverlap(LocalDate start1, LocalDate end1, 
                                       LocalDate start2, LocalDate end2) {
        return start1.isBefore(end2) && start2.isBefore(end1);
    }

    /**
     * Retrieves all reservations for a specific customer.
     *
     * @param customer The customer to find reservations for.
     * @return A Collection of their Reservations.
     */
    public Collection<Reservation> getCustomersReservation(Customer customer) {
        // Use a stream to filter the list and find matching reservations
        return allReservations.stream()
                .filter(reservation -> reservation.getCustomer().equals(customer))
                .collect(Collectors.toList());
    }

    /**
     * Prints all reservations currently in the system.
     * (As required by the task list)
     */
    public void printAllReservation() {
        if (allReservations.isEmpty()) {
            System.out.println("No reservations found in the system.");
        } else {
            System.out.println("--- All Reservations ---");
            for (Reservation reservation : allReservations) {
                System.out.println(reservation);
                System.out.println("--------------------");
            }
        }
    }

    // A helper method (not in the task list, but useful for the admin menu later)
    public Collection<IRoom> getAllRooms() {
        return allRooms.values();
    }
}
