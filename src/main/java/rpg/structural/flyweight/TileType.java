package rpg.structural.flyweight;

import java.util.Objects;

public class TileType {
    private final String name;
    private final String symbol;
    private final String color;

    public TileType(String name, String symbol, String color) {
        this.name = Objects.requireNonNull(name);
        this.symbol = Objects.requireNonNull(symbol);
        this.color = Objects.requireNonNull(color);
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getColor() {
        return color;
    }
}