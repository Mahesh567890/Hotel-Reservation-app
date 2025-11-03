import api.HotelResource;
import model.IRoom;
import model.Reservation;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Scanner;

/**
 * Handles all display and logic for the Main Menu.
 */
public class MainMenu {

    private final InputHandler input;
    private final AdminMenu adminMenu;
    private final HotelResource hotelResource;

    public MainMenu(Scanner scanner) {
        this.input = new InputHandler(scanner);
        this.adminMenu = new AdminMenu(scanner); // Create an instance of AdminMenu
        this.hotelResource = new HotelResource();
    }

    /**
     * Starts the main loop for the entire application.
     */
    public void start() {
        boolean keepRunning = true;
        while (keepRunning) {
            printMainMenu();
            int selection = input.getInt("Please select an option (1-5):");

            // Per the rubric, we use a switch statement
            switch (selection) {
                case 1:
                    handleFindAndReserveRoom();
                    break;
                case 2:
                    handleSeeMyReservations();
                    break;
                case 3:
                    handleCreateAccount();
                    break;
                case 4:
                    // Open the admin menu
                    adminMenu.start();
                    break;
                case 5:
                    // Exit the application
                    System.out.println("Thank you for using the Hotel Reservation Application. Goodbye!");
                    keepRunning = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-5.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n--- Welcome to the Hotel Reservation Application ---");
        System.out.println("1. Find and reserve a room");
        System.out.println("2. See my reservations");
        System.out.println("3. Create an account");
        System.out.println("4. Admin");
        System.out.println("5. Exit");
    }

    private void handleCreateAccount() {
        System.out.println("--- Create an Account ---");
        // This will now use the stricter email validation from InputHandler/Customer
        String email = input.getEmail("Enter your email (format: name@domain.com):");
        String firstName = input.getString("Enter your first name:");
        String lastName = input.getString("Enter your last name:");

        try {
            hotelResource.createACustomer(email, firstName, lastName);
            System.out.println("Account created successfully!");
        } catch (Exception e) {
            System.out.println("Error creating account: " + e.getMessage());
        }
    }

    private void handleSeeMyReservations() {
        System.out.println("--- My Reservations ---");
        String email = input.getEmail("Please enter your account email:");
        
        Collection<Reservation> reservations = hotelResource.getCustomersReservations(email);
        if (reservations == null || reservations.isEmpty()) {
            System.out.println("You have no reservations.");
        } else {
            reservations.forEach(System.out::println);
        }
    }

    /**
     * UPDATED: This method now includes:
     * 1. Check-out date validation (must be after check-in).
     * 2. Recommended rooms logic (searches +7 days if no rooms are found).
     */
    private void handleFindAndReserveRoom() {
        System.out.println("--- Find and Reserve a Room ---");

        // 1. Get dates
        LocalDate checkIn = input.getDate("Enter Check-In Date");
        LocalDate checkOut;

        // NEW VALIDATION: Loop until check-out is AFTER check-in
        while (true) {
            checkOut = input.getDate("Enter Check-Out Date");
            if (checkOut.isAfter(checkIn)) {
                break; // Valid date range
            } else {
                System.out.println("Error: Check-Out date must be at least one day after the Check-In date.");
            }
        }

        // 2. Find available rooms
        Collection<IRoom> availableRooms = hotelResource.findARoom(checkIn, checkOut);

        // NEW LOGIC: If no rooms, check for recommended dates
        if (availableRooms.isEmpty()) {
            System.out.println("Sorry, no rooms are available for those dates.");

            // Calculate recommended dates (+7 days)
            LocalDate recommendedCheckIn = checkIn.plusDays(7);
            LocalDate recommendedCheckOut = checkOut.plusDays(7);
            
            // Search again with new dates
            availableRooms = hotelResource.findARoom(recommendedCheckIn, recommendedCheckOut);
            
            if (availableRooms.isEmpty()) {
                // Still no rooms, exit the process
                System.out.println("No rooms were found for the alternate dates either.");
                return;
            }
            
            // Rooms found for alternate dates
            System.out.println("However, we found availability for the week after:");
            System.out.println("Recommended Check-In: " + recommendedCheckIn);
            System.out.println("Recommended Check-Out: " + recommendedCheckOut);
            availableRooms.forEach(System.out::println);

            if (!input.getYesNo("Would you like to book one of these rooms for these new dates?")) {
                return; // User said no
            }
            
            // User said yes, so we update the dates for the booking
            checkIn = recommendedCheckIn;
            checkOut = recommendedCheckOut;
        } else {
            // Rooms were found on the first try
            System.out.println("Available rooms:");
            availableRooms.forEach(System.out::println);

            if (!input.getYesNo("Would you like to book one of these rooms?")) {
                return; // User said no
            }
        }

        // 3. Book the room
        String email = input.getEmail("Please enter your account email:");
        if (hotelResource.getCustomer(email) == null) {
            System.out.println("Error: No account found with that email. Please create an account first.");
            return;
        }

        String roomNumber = input.getString("Enter the room number you'd like to reserve:");
        IRoom selectedRoom = hotelResource.getRoom(roomNumber);

        // 4. Validate their choice
        if (selectedRoom == null || !availableRooms.contains(selectedRoom)) {
            System.out.println("Error: That is not one of the available room numbers.");
            return;
        }

        // 5. Book it! (Uses the correct checkIn/checkOut dates)
        Reservation reservation = hotelResource.bookARoom(email, selectedRoom, checkIn, checkOut);
        System.out.println("Reservation successful!");
        System.out.println(reservation);
    }
}