package uzb.aziz;

import uzb.aziz.entity.clientside.Client;
import uzb.aziz.entity.clientside.Order;
import uzb.aziz.entity.clientside.OrderItem;
import uzb.aziz.entity.enums.OrderStatus;
import uzb.aziz.entity.enums.ToppingCategory;
import uzb.aziz.entity.enums.VegetableType;
import uzb.aziz.entity.interfaces.HotDogMenuDisplay;
import uzb.aziz.entity.payment.CardPayment;
import uzb.aziz.entity.payment.CashPayment;
import uzb.aziz.entity.product_side.CheeseTopping;
import uzb.aziz.entity.product_side.HotDog;
import uzb.aziz.entity.product_side.HotDogFactory;
import uzb.aziz.entity.product_side.JalapenoTopping;
import uzb.aziz.entity.product_side.SauceTopping;
import uzb.aziz.entity.product_side.ToppingDecorator;
import uzb.aziz.entity.product_side.VegetableTopping;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class ConsoleUI {
    /** Keys understood by HotDogFactory, in menu order. */
    private static final String[] HOT_DOG_KEYS = {"classic", "chicken", "vegan"};
    private static final String[] HOT_DOG_LABELS = {"Classic hot dog", "Chicken hot dog", "Vegan hot dog"};
    private static final String[] SAUCES = {"ketchup", "mustard", "BBQ"};
    private static final int MAX_QUANTITY = 10;
    private static final String EMPTY_ORDER_MESSAGE = "Your order is empty. Please add a hot dog first.";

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

    /** Option 1: choose a hot dog, add toppings, choose a quantity and add it to the order. */
    private void addHotDog() {
        // 1. Show the three hot dogs (each one is built by the factory, so prices are always current).
        System.out.println();
        System.out.println("===== Our hot dogs =====");
        for (int i = 0; i < HOT_DOG_KEYS.length; i++) {
            HotDogMenuDisplay sample = factory.createHotDog(HOT_DOG_KEYS[i]);
            System.out.printf(Locale.US, "%d. %-16s $%.2f%n", i + 1, HOT_DOG_LABELS[i], sample.getPrice());
        }
        System.out.println("0. Back to the main menu");
        int choice = readInt("Which hot dog would you like? ", 0, HOT_DOG_KEYS.length);
        if (choice == 0) {
            return;
        }

        // 2. Create it with the factory (creational pattern).
        HotDogMenuDisplay hotDog = factory.createHotDog(HOT_DOG_KEYS[choice - 1]);
        notifyUser("You chose", hotDog);

        // 3. Wrap it in toppings (decorator pattern).
        hotDog = addToppings(hotDog);

        // 4. Quantity.
        int quantity = readInt("How many would you like (1-" + MAX_QUANTITY + ")? ", 1, MAX_QUANTITY);

        // 5. Confirm and add to the order.
        System.out.printf(Locale.US, "%nYou are adding %d x %s%nSubtotal: $%.2f%n",
                quantity, hotDog.getDescription(), hotDog.getPrice() * quantity);
        if (!readYesNo("Add this to your order? (y/n): ")) {
            System.out.println("No problem, the hot dog was not added.");
            return;
        }
        Order order = ensureActiveOrder();
        order.addItem(new OrderItem(hotDog, quantity));
        System.out.printf(Locale.US, "Added to your order. Your order now has %d item(s), total: $%.2f%n",
                order.getItemList().size(), order.getTotal());
    }

    /** Lets the user add toppings one by one until they choose "Done". Returns the decorated hot dog. */
    private HotDogMenuDisplay addToppings(HotDogMenuDisplay hotDog) {
        HotDog base = (HotDog) hotDog;   // the plain hot dog decides which toppings it accepts
        Map<ToppingCategory, Integer> used = new EnumMap<>(ToppingCategory.class);

        while (true) {
            System.out.println();
            System.out.println("===== Toppings =====");
            System.out.println("1. Cheddar cheese      +$0.60");
            System.out.println("2. Vegetable           +$0.40");
            System.out.println("3. Pickled jalapeno    +$0.55");
            System.out.println("4. Sauce (15 ml)       +$0.30");
            System.out.println("0. Done with toppings");
            int choice = readInt("Choose a topping: ", 0, 4);
            if (choice == 0) {
                return hotDog;
            }

            ToppingDecorator topping = switch (choice) {
                case 1 -> new CheeseTopping(hotDog, "cheese", ToppingCategory.CHEESE, 1, "cheddar");
                case 2 -> new VegetableTopping(hotDog, "vegetable", ToppingCategory.VEGETABLE,
                        chooseVegetable(), 1, 0.40);
                case 3 -> new JalapenoTopping(hotDog, "jalapeno", ToppingCategory.VEGETABLE,
                        VegetableType.PICKLE, 1, 0.30, true, 5, 2);
                default -> new SauceTopping(hotDog, "sauce", ToppingCategory.SAUCE,
                        chooseSauce(), 15, 0);
            };

            ToppingCategory category = topping.getCategory();
            int count = used.getOrDefault(category, 0);
            if (count >= category.getMaxPerOrder()) {
                System.out.printf("Sorry, you can add at most %d %s topping(s) to one hot dog.%n",
                        category.getMaxPerOrder(), category.name().toLowerCase());
            } else if (!base.acceptsTopping(topping)) {
                System.out.println("Sorry, this topping is not available for this hot dog.");
            } else {
                hotDog = topping;
                used.put(category, count + 1);
                notifyUser("Topping added", hotDog);
            }
        }
    }

    private VegetableType chooseVegetable() {
        VegetableType[] types = VegetableType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, types[i].name().toLowerCase());
        }
        return types[readInt("Choose a vegetable: ", 1, types.length) - 1];
    }

    private String chooseSauce() {
        for (int i = 0; i < SAUCES.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, SAUCES[i]);
        }
        return SAUCES[readInt("Choose a sauce: ", 1, SAUCES.length) - 1];
    }

    /** Notification shown after every change to the hot dog. */
    private void notifyUser(String title, HotDogMenuDisplay hotDog) {
        System.out.printf(Locale.US, "%s: %s%nCurrent price: $%.2f%n", title, hotDog.getDescription(), hotDog.getPrice());
    }

    private void viewOrder() {
        System.out.println("\n--- Your order ---");
        this.client.getCurrentOrder().read();
    }

    private void changeQuantity() {
        Order order = ensureActiveOrder();
        if (order.isEmpty()) {
            System.out.println(EMPTY_ORDER_MESSAGE);
            return;
        }
        viewOrder();
        int index = readInt("Item number: ", 1, order.getItemList().size()) - 1;
        int quantity = readInt("New quantity (1-" + MAX_QUANTITY + "): ", 1, MAX_QUANTITY);
        order.getItemList().get(index).setQuantity(quantity);
        System.out.printf(Locale.US, "Quantity updated. New order total: $%.2f%n", order.getTotal());
    }

    private void removeItem() {
        Order order = ensureActiveOrder();
        if (order.isEmpty()) {
            System.out.println(EMPTY_ORDER_MESSAGE);
            return;
        }
        viewOrder();
        int index = readInt("Item number to remove: ", 1, order.getItemList().size()) - 1;
        order.removeItem(index);
        System.out.printf(Locale.US, "Item removed. New order total: $%.2f%n", order.getTotal());
    }

    private void checkOut() {
        Order order = ensureActiveOrder();
        if (order.isEmpty()) {
            System.out.println(EMPTY_ORDER_MESSAGE);
            return;
        }
        viewOrder();
        System.out.println();
        System.out.println("How would you like to pay?");
        System.out.println("1. Cash");
        System.out.println("2. Card");
        if (readInt("Payment method: ", 1, 2) == 1) {
            double cash = readPositiveDouble("Cash handed over (USD)");
            order.setPaymentMethod(new CashPayment("USD", cash));
        } else {
            long number = readCardNumber("Card number (16 digits)");
            int pin = readPin("PIN (4 digits)");
            order.setPaymentMethod(new CardPayment(number, pin));
        }

        if (!order.checkOut()) {
            order.setPaymentMethod(null);
            System.out.println("Sorry, the payment failed: " + order.getPaymentMessage());
            System.out.println("Your order is still open. You can try to check out again.");
            return;
        }

        System.out.println();
        System.out.println("Payment accepted! " + order.getPaymentMessage());
        System.out.println(describeStatus(order.getStatus()));
        while (order.getStatus() != OrderStatus.READY) {
            order.update();
            System.out.println(describeStatus(order.getStatus()));
        }
        client.closeOrder();
        System.out.println("Enjoy your hot dog! You can start a new order from the main menu.");
    }

    /** Friendly text for each order status. */
    private String describeStatus(OrderStatus status) {
        return switch (status) {
            case PENDING -> "Your order is waiting for payment.";
            case ACCEPTED -> "Your order has been accepted.";
            case PREPARING -> "Your order is being prepared...";
            case READY -> "Your order is ready!";
        };
    }

    /** Reads a non-empty, trimmed line; the prompt is shown with ": " after it. */
    private String readLine(String prompt) {
        String line;
        do {
            System.out.print(prompt + ": ");
            line = scanner.nextLine().trim();
        } while (line.isEmpty());
        return line;
    }

    /** Reads an amount of money greater than 0 (rejects letters, NaN, Infinity and negatives). */
    private double readPositiveDouble(String prompt) {
        while (true) {
            try {
                double value = Double.parseDouble(readLine(prompt));
                if (Double.isFinite(value) && value > 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("Please enter an amount greater than 0, for example 20 or 20.50.");
        }
    }

    /** Reads exactly 16 digits (spaces between groups are allowed). */
    private long readCardNumber(String prompt) {
        while (true) {
            String digits = readLine(prompt).replace(" ", "");
            if (digits.matches("[1-9]\\d{15}")) {
                return Long.parseLong(digits);
            }
            System.out.println("Please enter the 16 digits of your card number.");
        }
    }

    /** Reads exactly 4 digits. */
    private int readPin(String prompt) {
        while (true) {
            String pin = readLine(prompt);
            if (pin.matches("\\d{4}")) {
                return Integer.parseInt(pin);
            }
            System.out.println("Please enter exactly 4 digits.");
        }
    }

    private void cancelOrder() {
//        if (this.readYesNo("Cancel the whole order (y/n): ")) {
//            this.client.getCurrentOrder().terminate();
//            System.out.println("Order cancelled.");
//        }
        Order order = ensureActiveOrder();
        if (order.isEmpty()){
            System.out.println("Order is empty!");
            return;
        }
        if(this.readYesNo("Cancel the whole order? (y/n):")) {
            order.terminate(); // just terminating the order
            System.out.println("Your order has been cancelled.");
        }else{
            System.out.println("No problem, your order is still open");
        }
    }

    // input helpers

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





    /** Reads y/yes or n/no (any case); asks again on anything else. */
    private boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().toLowerCase();
            if (line.equals("y") || line.equals("yes")) {
                return true;
            }
            if (line.equals("n") || line.equals("no")) {
                return false;
            }
            System.out.println("Please type y for yes or n for no.");
        }
    }
}
