
import model.Customer;
import model.RoomType;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * A robust helper class for handling all user console input.
 * It loops until valid input is received.
 */
public class InputHandler {

    private final Scanner scanner;

    public InputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    // ... (getInt, getDouble, getYesNo, getString methods are unchanged) ...

    /**
     * Gets a valid email from the user, reusing our Customer validation.
     */
    public String getEmail(String prompt) {
        while (true) {
            String email = getString(prompt);
            try {
                // We "test" the email by trying to create a dummy customer.
                // This reuses our regex validation from the model.
                new Customer("Test", "User", email);
                return email; // If it doesn't throw, it's valid
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage()); // Prints the new error message
            }
        }
    }

    /**
     * Gets a valid RoomType from the user.
     */
    public RoomType getRoomType(String prompt) {
        while (true) {
            int choice = getInt(prompt + " (1=SINGLE, 2=DOUBLE)");
            if (choice == 1) {
                return RoomType.SINGLE;
            } else if (choice == 2) {
                return RoomType.DOUBLE;
            } else {
                System.out.println("Invalid choice. Please enter 1 or 2.");
            }
        }
    }

    /**
     * Gets a valid date from the user.
     * UPDATED: Now checks that the date is not in the past.
     */
    public LocalDate getDate(String prompt) {
        while (true) {
            String dateString = getString(prompt + " (yyyy-mm-dd)");
            try {
                LocalDate parsedDate = LocalDate.parse(dateString);
                
                // NEW VALIDATION: Check if the date is before today
                if (parsedDate.isBefore(LocalDate.now())) {
                    System.out.println("Error: Date cannot be in the past.");
                } else {
                    return parsedDate;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-mm-dd.");
            }
        }
    }
    
    // ... (rest of the class is unchanged) ...
    public int getInt(String prompt) {
        while (true) {
            try {
                System.out.println(prompt);
                int selection = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character
                return selection;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the bad input
            }
        }
    }
    
    public double getDouble(String prompt) {
        while (true) {
            try {
                System.out.println(prompt);
                double price = scanner.nextDouble();
                scanner.nextLine(); // Consume the newline character
                return price;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (e.g., 129.99).");
                scanner.nextLine(); // Clear the bad input
            }
        }
    }
    
    public boolean getYesNo(String prompt) {
        while (true) {
            String input = getString(prompt + " (y/n)").toLowerCase();
            if ("y".equals(input) || "yes".equals(input)) {
                return true;
            } else if ("n".equals(input) || "no".equals(input)) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter 'y' or 'n'.");
            }
        }
    }
    
    public String getString(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println("Input cannot be empty.");
            } else {
                return input;
            }
        }
    }
}