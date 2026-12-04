package rpg.structural.flyweight;

import java.util.Objects;

public class Tile {
    private final int x;
    private final int y;
    private final TileType type;

    public Tile(int x, int y, TileType type) {
        this.x = x;
        this.y = y;
        this.type = Objects.requireNonNull(type);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public TileType getType() {
        return type;
    }
}