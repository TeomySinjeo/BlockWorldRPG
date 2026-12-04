package rpg.structural.adapter;

public interface Inventory {
    void addItem(String item);

    boolean hasItem(String item);

    boolean removeItem(String item);
}