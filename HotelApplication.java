import java.util.Scanner;

/**
 * Main entry point for the Hotel Reservation Application.
 */
public class HotelApplication {

    public static void main(String[] args) {
        // Create a single scanner to be passed to all menus
        Scanner scanner = new Scanner(System.in);
        
        // Create and start the main menu
        MainMenu mainMenu = new MainMenu(scanner);
        mainMenu.start();
        
        // Close the scanner when the application exits
        scanner.close();
    }
}