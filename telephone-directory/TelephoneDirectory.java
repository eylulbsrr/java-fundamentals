import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class TelephoneDirectory {
    private final TreeMap<TelephoneNumber, TelephoneEntry> entries = new TreeMap<>();

    public void add(TelephoneEntry entry) {
        entries.put(entry.getTelephoneNumber(), entry);
    }

    public void display() {
        Iterator<Map.Entry<TelephoneNumber, TelephoneEntry>> iterator =
                entries.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<TelephoneNumber, TelephoneEntry> entry = iterator.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue().description());
        }
    }
}
