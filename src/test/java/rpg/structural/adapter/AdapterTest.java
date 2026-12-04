package rpg.structural.adapter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdapterTest {
    private Inventory inventory;

    @BeforeEach
    void setUp() {
        LegacyInventory legacyInventory = new LegacyInventory();
        inventory = new LegacyInventoryAdapter(legacyInventory);
    }

    @Test
    void shouldAddItem() {
        inventory.addItem("Железный Меч");

        assertTrue(inventory.hasItem("Железный Меч"));
    }

    @Test
    void shouldRemoveItem() {
        inventory.addItem("Зелье Регенерации");

        boolean removed = inventory.removeItem("Зелье Регенерации");

        assertTrue(removed);
        assertFalse(inventory.hasItem("Зелье Регенерации"));
    }

    @Test
    void shouldReturnFalseWhenRemovingMissingItem() {
        boolean removed = inventory.removeItem("Неизвестный предмет");

        assertFalse(removed);
    }
}