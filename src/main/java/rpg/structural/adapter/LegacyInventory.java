package rpg.structural.adapter;

import java.util.HashSet;
import java.util.Set;

public class LegacyInventory {
    private final Set<String> storedItems = new HashSet<>();

    public void storeItem(String item) {
        storedItems.add(item);
    }

    public boolean containsItem(String item) {
        return storedItems.contains(item);
    }

    public boolean takeItem(String item) {
        return storedItems.remove(item);
    }
}
