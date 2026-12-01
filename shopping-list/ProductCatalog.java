import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Reads the product catalog from a CSV file and groups products by category. */
public class ProductCatalog {

    private static final String SEPARATOR = ",";

    private final Map<String, List<String>> productsByCategory = new LinkedHashMap<>();

    public ProductCatalog(Path file) throws CatalogException {
        load(file);
    }

    private void load(Path file) throws CatalogException {
        List<String> lines;
        try {
            lines = Files.readAllLines(file);
        } catch (IOException e) {
            throw new CatalogException("Cannot read catalog file: " + file, e);
        }

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(SEPARATOR, 2);
            if (parts.length < 2 || parts[0].isBlank() || parts[1].isBlank()) {
                throw new CatalogException("Invalid line " + (i + 1) + ": " + line);
            }
            productsByCategory
                    .computeIfAbsent(parts[0].trim(), k -> new ArrayList<>())
                    .add(parts[1].trim());
        }

        if (productsByCategory.isEmpty()) {
            throw new CatalogException("Catalog is empty: " + file);
        }
    }

    public List<String> getCategories() {
        return new ArrayList<>(productsByCategory.keySet());
    }

    public List<String> getProducts(String category) {
        List<String> products = productsByCategory.get(category);
        return products == null ? new ArrayList<>() : new ArrayList<>(products);
    }
}
