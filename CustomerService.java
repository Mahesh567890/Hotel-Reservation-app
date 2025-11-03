package service;
import model.Customer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Service class for all customer-related operations.
 * This class is a Singleton.
 */
public class CustomerService {

    // 1. Static reference for the singleton instance
    private static final CustomerService INSTANCE = new CustomerService();

    // 2. Collection to store customers
    // Using a Map allows for quick lookup by email (which is our unique key)
    private final Map<String, Customer> customers = new HashMap<>();

    // 3. Private constructor to prevent outside instantiation
    private CustomerService() {}

    // 4. Public method to get the single static instance
    public static CustomerService getInstance() {
        return INSTANCE;
    }

    /**
     * Adds a new customer to the collection.
     *
     * @param email     The customer's email.
     * @param firstName The customer's first name.
     * @param lastName  The customer's last name.
     */
    public void addCustomer(String email, String firstName, String lastName) {
        try {
            // The Customer constructor handles email validation
            Customer customer = new Customer(firstName, lastName, email);
            
            // Put the customer in the map, using the email as the key
            // This also handles duplicates: a new entry with the same email will overwrite the old one.
            customers.put(email, customer);
            
        } catch (IllegalArgumentException ex) {
            // We catch the exception from the Customer constructor
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Retrieves a customer by their email.
     *
     * @param customerEmail The email of the customer to find.
     * @return The Customer object, or null if not found.
     */
    public Customer getCustomer(String customerEmail) {
        return customers.get(customerEmail);
    }

    /**
     * Retrieves all customers in the system.
     *
     * @return A Collection of all Customer objects.
     */
    public Collection<Customer> getAllCustomers() {
        return customers.values();
    }
}