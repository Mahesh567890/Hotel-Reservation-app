package model;

import java.util.regex.Pattern;

/**
 * Class to model a Customer.
 * Includes email validation.
 */
public class Customer {

    private final String firstName;
    private final String lastName;
    private final String email;

    // UPDATED: Using the stricter RegEx pattern from the review
    private static final String EMAIL_REGEX = "^(.+)@(.+)\\.(com|org|net|co)$";
    private static final Pattern pattern = Pattern.compile(EMAIL_REGEX);

    /**
     * Constructor for the Customer class.
     *
     * @param firstName The customer's first name.
     * @param lastName  The customer's last name.
     * @param email     The customer's email (must be a valid format).
     * @throws IllegalArgumentException if the email format is invalid.
     */
    public Customer(String firstName, String lastName, String email) {
        // Validate email format
        if (!pattern.matcher(email).matches()) {
            // UPDATED: More specific error message
            throw new IllegalArgumentException("Error: Invalid email format. " +
                    "Email must end in .com, .org, .net, or .co");
        }
        
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // --- Public Getters ---
    
    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getEmail() {
        return this.email;
    }

    /**
     * Provides a clear string representation of the customer.
     */
    @Override
    public String toString() {
        return "Customer: " + firstName + " " + lastName + " | Email: " + email;
    }
}