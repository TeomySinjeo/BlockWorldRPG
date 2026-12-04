package rpg.structural.flyweight;

import java.util.HashMap;
import java.util.Map;

public class TileFactory {
    private final Map<String, TileType> tileTypes = new HashMap<>();

    public TileType getTileType(String name, String symbol, String color) {
        return tileTypes.computeIfAbsent(
                name,
                key -> new TileType(name, symbol, color)
        );
    }

    public int getCreatedTypesCount() {
        return tileTypes.size();
    }
}
