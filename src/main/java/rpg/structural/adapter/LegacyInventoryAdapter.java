package rpg.structural.adapter;

import java.util.Objects;

public class LegacyInventoryAdapter implements Inventory {
    private final LegacyInventory legacyInventory;

    public LegacyInventoryAdapter(LegacyInventory legacyInventory) {
        this.legacyInventory = Objects.requireNonNull(legacyInventory);
    }

    @Override
    public void addItem(String item) {
        legacyInventory.storeItem(item);
    }

    @Override
    public boolean hasItem(String item) {
        return legacyInventory.containsItem(item);
    }

    @Override
    public boolean removeItem(String item) {
        return legacyInventory.takeItem(item);
    }
}