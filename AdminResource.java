package api;

import model.Customer;
import model.IRoom;
import service.CustomerService;
import service.ReservationService;

import java.util.Collection;
import java.util.List;

/**
 * API layer for administrative operations.
 * This class provides a static reference to the services.
 */
public class AdminResource {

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
     * Adds a collection of rooms to the system.
     * Note: The task list shows "List<IRoom> rooms".
     */
    public void addRoom(List<IRoom> rooms) {
        for (IRoom room : rooms) {
            reservationService.addRoom(room);
        }
    }

    /**
     * Retrieves all rooms in the hotel.
     */
    public Collection<IRoom> getAllRooms() {
        return reservationService.getAllRooms();
    }

    /**
     * Retrieves all customers in the system.
     */
    public Collection<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    /**
     * Prints all reservations in the system to the console.
     */
    public void displayAllReservations() {
        reservationService.printAllReservation();
    }
}
