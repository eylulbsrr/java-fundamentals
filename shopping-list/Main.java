import java.nio.file.Path;
import java.util.Scanner;

/** Program entry point: loads the catalog and starts the application. */
public class Main {

    private static final Path CATALOG_FILE = Path.of("products.csv");

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ProductCatalog catalog = new ProductCatalog(CATALOG_FILE);
            new ShoppingApp(catalog, scanner).run();
        } catch (CatalogException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
