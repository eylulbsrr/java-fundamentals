import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

/** Console menu that lets the user manage the shopping list. */
public class ShoppingApp {

    private static final Path LIST_FILE = Path.of("shopping_list.csv");

    private final ProductCatalog catalog;
    private final ShoppingList shoppingList = new ShoppingList();
    private final Scanner scanner;

    public ShoppingApp(ProductCatalog catalog, Scanner scanner) {
        this.catalog = catalog;
        this.scanner = scanner;
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            switch (readInt("Your choice (0-4): ")) {
                case 1 -> addProduct();
                case 2 -> showList();
                case 3 -> removeProduct();
                case 4 -> saveList();
                case 0 -> running = false;
                default -> System.out.println("Unknown option, please try again.");
            }
        }
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== Shopping list ===");
        System.out.println("1) Add a product");
        System.out.println("2) Show shopping list");
        System.out.println("3) Remove a product");
        System.out.println("4) Save shopping list to disk");
        System.out.println("0) Exit");
    }

    private void addProduct() {
        String category = choose("Available categories:", catalog.getCategories());
        if (category == null) {
            return;
        }
        String product = choose("Products in " + category + ":", catalog.getProducts(category));
        if (product == null) {
            return;
        }
        if (shoppingList.add(category, product)) {
            System.out.println(product + " was added to the list.");
        } else {
            System.out.println(product + " is already on the list.");
        }
    }

    private void showList() {
        if (shoppingList.isEmpty()) {
            System.out.println("The shopping list is empty.");
            return;
        }
        System.out.println();
        System.out.println("Your shopping list:");
        for (String category : shoppingList.getCategories()) {
            System.out.println(category + ":");
            for (String product : shoppingList.getProducts(category)) {
                System.out.println("  - " + product);
            }
        }
    }

    private void removeProduct() {
        if (shoppingList.isEmpty()) {
            System.out.println("The shopping list is empty, nothing to remove.");
            return;
        }
        String category = choose("Categories on your list:", shoppingList.getCategories());
        if (category == null) {
            return;
        }
        String product = choose("Products in " + category + ":", shoppingList.getProducts(category));
        if (product == null) {
            return;
        }
        if (shoppingList.remove(category, product)) {
            System.out.println(product + " was removed from the list.");
        }
    }

    private void saveList() {
        try {
            shoppingList.save(LIST_FILE);
            System.out.println("Shopping list saved to " + LIST_FILE.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Could not save the shopping list: " + e.getMessage());
        }
    }

    private String choose(String title, List<String> options) {
        System.out.println();
        System.out.println(title);
        for (int i = 0; i < options.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + options.get(i));
        }
        System.out.println("  0) Back");
        int choice = readInt("Select a number (0 to go back): ");
        if (choice == 0) {
            return null;
        }
        if (choice < 1 || choice > options.size()) {
            System.out.println("Invalid selection.");
            return null;
        }
        return options.get(choice - 1);
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
