package rpg.structural.bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BridgeTest {

    @Test
    void shouldRenderPlayer() {
        Renderer renderer = new ConsoleRenderer();
        PlayerEntity player = new PlayerEntity("Коля", 100, renderer);

        assertEquals(
                "Игрок [Коля] - HP: 100",
                player.render()
        );
    }

    @Test
    void shouldRenderEnemy() {
        Renderer renderer = new ConsoleRenderer();
        EnemyEntity enemy = new EnemyEntity("Ведьма", 130, renderer);

        assertEquals(
                "Враждебный моб [Ведьма] - HP: 130",
                enemy.render()
        );
    }

    @Test
    void shouldUpdateHealthAfterDamage() {
        PlayerEntity player = new PlayerEntity(
                "Игрок", 100, new ConsoleRenderer()
        );

        player.takeDamage(30);

        assertEquals(70, player.getHealth());
        assertEquals(
                "Игрок [Игрок] - HP: 70",
                player.render()
        );
    }

    @Test
    void shouldAllowDifferentRenderers() {
        Renderer customRenderer =
                (type, name, health) -> name + " (" + health + ")";

        PlayerEntity player = new PlayerEntity(
                "Коля", 100, customRenderer
        );

        assertEquals("Коля (100)", player.render());
    }

    @Test
    void shouldNotAllowNegativeHealth() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PlayerEntity(
                        "Коля", -10, new ConsoleRenderer()
                )
        );
    }
}
