package uzb.aziz.entity;

import uzb.aziz.entity.clientside.Client;
import uzb.aziz.entity.clientside.Order;
import uzb.aziz.entity.product_side.HotDogFactory;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class ConsoleUI {
    private final HotDogFactory factory;
    private final Client client;
    private final Scanner scanner;
    private boolean running;

    public ConsoleUI() {
        this.factory = new HotDogFactory();
        this.client = new Client("Guest", null);
        this.scanner = new Scanner(System.in);
        this.running = false;
    }

    /** Main entry point of the Hot Dog Shop: shows the menu until the user exits. */
    public void start() {
        running = true;
        System.out.println("Welcome to the Hot Dog Shop!");

        while (running) {
            try {
                ensureActiveOrder();
                printMenu();
                int choice = readInt("Please choose an option: ", 0, 6);
                handleChoice(choice);
            } catch (NoSuchElementException e) {
                // Input stream closed (e.g. Ctrl+D): stop quietly instead of crashing.
                running = false;
            } catch (RuntimeException e) {
                System.out.println("Sorry, something went wrong: " + e.getMessage());
            }
        }
        System.out.println("Thank you for visiting the Hot Dog Shop. Goodbye!");
    }

    /** Makes sure the client always has an order to add items to. */
    private Order ensureActiveOrder() {
        Order order = client.getCurrentOrder();
        if (order == null) {
            order = client.startOrder();
        }
        return order;
    }

    private void printMenu() {
        System.out.println();
        System.out.println("===== Main menu =====");
        System.out.println("1. Add hot dog");
        System.out.println("2. View order");
        System.out.println("3. Change quantity");
        System.out.println("4. Remove item");
        System.out.println("5. Check out");
        System.out.println("6. Cancel order");
        System.out.println("0. Exit");
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1 -> addHotDog();
            case 2 -> viewOrder();
            case 3 -> changeQuantity();
            case 4 -> removeItem();
            case 5 -> checkOut();
            case 6 -> cancelOrder();
            case 0 -> running = false;
            default -> System.out.println("Please choose a number from the menu.");
        }
    }

    // ---- menu actions (filled in during the next steps) ----

    private void addHotDog() {
        System.out.println("Adding hot dogs will be available soon.");
    }

    private void viewOrder() {
        System.out.println("Viewing the order will be available soon.");
    }

    private void changeQuantity() {
        System.out.println("Changing the quantity will be available soon.");
    }

    private void removeItem() {
        System.out.println("Removing items will be available soon.");
    }

    private void checkOut() {
        System.out.println("Checkout will be available soon.");
    }

    private void cancelOrder() {
        System.out.println("Cancelling the order will be available soon.");
    }

    // ---- input helpers ----

    /** Reads a whole number between min and max; asks again on letters, blanks or out-of-range values. */
    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // fall through to the message below
            }
            System.out.printf("Please enter a number from %d to %d.%n", min, max);
        }
    }
}
