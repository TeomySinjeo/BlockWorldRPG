package rpg.structural.decorator;

public abstract class ItemDecorator implements Item {
    protected final Item wrappedItem;

    public ItemDecorator(Item wrappedItem) {
        this.wrappedItem = wrappedItem;
    }

    @Override
    public String getDescription() {
        return wrappedItem.getDescription();
    }

    @Override
    public int getPower() {
        return wrappedItem.getPower();
    }
}
