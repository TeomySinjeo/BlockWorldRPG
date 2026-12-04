package rpg.structural.decorator;

public class BasicItem implements Item {
    private final String description;
    private final int power;

    public BasicItem(String description, int power) {
        this.description = description;
        this.power = Math.max(0, power);
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public int getPower() {
        return power;
    }
}
