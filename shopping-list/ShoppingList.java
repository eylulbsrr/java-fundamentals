import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Holds the user's selected products by category and saves them to a CSV file. */
public class ShoppingList {

    private final Map<String, List<String>> itemsByCategory = new LinkedHashMap<>();

    public boolean add(String category, String product) {
        List<String> products = itemsByCategory.computeIfAbsent(category, k -> new ArrayList<>());
        if (products.contains(product)) {
            return false;
        }
        products.add(product);
        return true;
    }

    public boolean remove(String category, String product) {
        List<String> products = itemsByCategory.get(category);
        if (products == null || !products.remove(product)) {
            return false;
        }
        if (products.isEmpty()) {
            itemsByCategory.remove(category);
        }
        return true;
    }

    public List<String> getCategories() {
        return new ArrayList<>(itemsByCategory.keySet());
    }

    public List<String> getProducts(String category) {
        List<String> products = itemsByCategory.get(category);
        return products == null ? new ArrayList<>() : new ArrayList<>(products);
    }

    public boolean isEmpty() {
        return itemsByCategory.isEmpty();
    }

    public void save(Path file) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : itemsByCategory.entrySet()) {
            for (String product : entry.getValue()) {
                lines.add(entry.getKey() + "," + product);
            }
        }
        Files.write(file, lines);
    }
}
