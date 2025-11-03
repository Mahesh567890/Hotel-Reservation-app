import model.Customer; // Import the Customer class

/**
 * A simple driver class to test the Customer model
 * and its email validation.
 */
public class Driver {

    public static void main(String[] args) {
        
        // 1. Test a valid Customer object
        System.out.println("--- Testing valid customer ---");
        Customer customer = new Customer("first", "second", "j@domain.com");
        System.out.println(customer); // This will use your overridden toString() method

        
        // 2. Test the email validation
        System.out.println("\n--- Testing invalid customer email ---");
        try {
            // This line should fail and throw an exception
            Customer badCustomer = new Customer("first", "second", "email");
            System.out.println(badCustomer); // This should not be printed
        } catch (IllegalArgumentException ex) {
            // This is the expected result
            System.out.println("Successfully caught expected error:");
            System.out.println(ex.getMessage());
        }
    }
}