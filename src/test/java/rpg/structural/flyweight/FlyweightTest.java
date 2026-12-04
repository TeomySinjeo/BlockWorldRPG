package rpg.structural.flyweight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlyweightTest {

    @Test
    void shouldReuseSameTileType() {
        TileFactory factory = new TileFactory();

        TileType grass1 = factory.getTileType(
                "Дерн", ".", "Зеленый"
        );

        TileType grass2 = factory.getTileType(
                "Дерн", ".", "Зеленый"
        );

        assertSame(grass1, grass2);
    }

    @Test
    void shouldCreateDifferentTileTypes() {
        TileFactory factory = new TileFactory();

        TileType grass = factory.getTileType(
                "Дерн", ".", "Зеленый"
        );

        TileType water = factory.getTileType(
                "Вода", "~", "Синий"
        );

        assertNotSame(grass, water);
    }

    @Test
    void shouldStoreTileCoordinates() {
        TileFactory factory = new TileFactory();

        TileType grass = factory.getTileType(
                "Дерн", ".", "Зеленый"
        );

        Tile tile = new Tile(10, 20, grass);

        assertEquals(10, tile.getX());
        assertEquals(20, tile.getY());
        assertSame(grass, tile.getType());
    }

    @Test
    void shouldCountCreatedTypes() {
        TileFactory factory = new TileFactory();

        factory.getTileType("Дерн", ".", "Зеленый");
        factory.getTileType("Вода", "~", "Синий");
        factory.getTileType("Дерн", ".", "Зеленый");

        assertEquals(2, factory.getCreatedTypesCount());
    }

    @Test
    void shouldReuseTypeAcrossDifferentTiles() {
        TileFactory factory = new TileFactory();

        TileType grass = factory.getTileType(
                "Дерн", ".", "Зеленый"
        );

        Tile first = new Tile(0, 0, grass);
        Tile second = new Tile(5, 8, grass);

        assertSame(first.getType(), second.getType());
        assertNotEquals(first.getX(), second.getX());
        assertNotEquals(first.getY(), second.getY());
    }
}
