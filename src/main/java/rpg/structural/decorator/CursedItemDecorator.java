package rpg.structural.decorator;

public class CursedItemDecorator extends ItemDecorator {

    public CursedItemDecorator(Item wrappedItem) {
        super(wrappedItem);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Проклятие";
    }

    @Override
    public int getPower() {
        return Math.max(0, super.getPower() - 500_000);
    }
}
