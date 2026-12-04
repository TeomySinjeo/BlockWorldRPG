package rpg.structural.decorator;

public class EnchantedItemDecorator extends ItemDecorator {

    public EnchantedItemDecorator(Item wrappedItem) {
        super(wrappedItem);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Зачарование";
    }

    @Override
    public int getPower() {
        return super.getPower() + 1_000_000;
    }
}
