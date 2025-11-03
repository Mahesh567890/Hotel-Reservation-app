
import api.AdminResource;
import model.FreeRoom;
import model.IRoom;
import model.Room;
import model.RoomType;

import java.util.Collections;
import java.util.Scanner;

/**
 * Handles all display and logic for the Admin Menu.
 */
public class AdminMenu {

    private final InputHandler input;
    private final AdminResource adminResource;

    public AdminMenu(Scanner scanner) {
        this.input = new InputHandler(scanner);
        this.adminResource = new AdminResource();
    }

    /**
     * Starts the main loop for the admin menu.
     */
    public void start() {
        boolean keepRunning = true;
        while (keepRunning) {
            printAdminMenu();
            int selection = input.getInt("Please select an option (1-5):");

            // Per the rubric, we use a switch statement
            switch (selection) {
                case 1:
                    handleSeeAllCustomers();
                    break;
                case 2:
                    handleSeeAllRooms();
                    break;
                case 3:
                    handleSeeAllReservations();
                    break;
                case 4:
                    handleAddARoom();
                    break;
                case 5:
                    // Exit this loop and return to the Main Menu
                    keepRunning = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-5.");
            }
        }
    }

    private void printAdminMenu() {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. See all Customers");
        System.out.println("2. See all Rooms");
        System.out.println("3. See all Reservations");
        System.out.println("4. Add a Room");
        System.out.println("5. Back to Main Menu");
    }

    private void handleSeeAllCustomers() {
        System.out.println("--- All Customers ---");
        adminResource.getAllCustomers().forEach(System.out::println);
    }

    private void handleSeeAllRooms() {
        System.out.println("--- All Rooms ---");
        adminResource.getAllRooms().forEach(System.out::println);
    }

    private void handleSeeAllReservations() {
        System.out.println("--- All Reservations ---");
        adminResource.displayAllReservations();
    }

    private void handleAddARoom() {
        System.out.println("--- Add a Room ---");
        String roomNumber = input.getString("Enter room number:");
        double price = input.getDouble("Enter price per night (enter 0 for a free room):");
        RoomType roomType = input.getRoomType("Enter room type");

        IRoom room;
        if (price == 0.0) {
            room = new FreeRoom(roomNumber, roomType);
        } else {
            room = new Room(roomNumber, price, roomType);
        }

        // The AdminResource API expects a List
        adminResource.addRoom(Collections.singletonList(room));
        System.out.println("Room added successfully!");
    }
}