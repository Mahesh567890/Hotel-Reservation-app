package api;

import model.Customer;
import model.IRoom;
import model.Reservation;
import service.CustomerService;
import service.ReservationService;

import java.time.LocalDate;
import java.util.Collection;

/**
 * API layer for customer-facing operations.
 * This class provides a static reference to the services.
 */
public class HotelResource {

    // Provide a static reference to the singleton services
    private static final CustomerService customerService = CustomerService.getInstance();
    private static final ReservationService reservationService = ReservationService.getInstance();

    /**
     * Retrieves a customer by their email.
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
     * Retrieves a room by its number.
     */
    public IRoom getRoom(String roomNumber) {
        return reservationService.getARoom(roomNumber);
    }

    /**
     * Books a room for a customer.
     */
    public Reservation bookARoom(String customerEmail, IRoom room,
            LocalDate checkIn, LocalDate checkOut) {
        // First, get the customer object using the email
        Customer customer = customerService.getCustomer(customerEmail);

        // Then, create the reservation
        return reservationService.reserveARoom(customer, room, checkIn, checkOut);
    }

    /**
     * Finds all available rooms for a given date range.
     */
    public Collection<IRoom> findARoom(LocalDate checkIn, LocalDate checkOut) {
        return reservationService.findRooms(checkIn, checkOut);
    }

    /**
     * Retrieves all reservations for a specific customer.
     */
    public Collection<Reservation> getCustomersReservations(String customerEmail) {
        Customer customer = customerService.getCustomer(customerEmail);
        return reservationService.getCustomersReservation(customer);
    }
}