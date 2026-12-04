package rpg.structural.decorator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DecoratorTest {

    @Test
    void shouldCreateBasicItem() {
        Item sword = new BasicItem("Винтовка", 1000000);

        assertEquals("Винтовка", sword.getDescription());
        assertEquals(1000000, sword.getPower());
    }

    @Test
    void shouldEnchantItem() {
        Item sword = new EnchantedItemDecorator(
                new BasicItem("Винтовка", 1000000)
        );

        assertEquals("Винтовка Зачарование", sword.getDescription());
        assertEquals(2000000, sword.getPower());
    }

    @Test
    void shouldCurseItem() {
        Item sword = new CursedItemDecorator(
                new BasicItem("Винтовка", 1000000)
        );

        assertEquals("Винтовка Проклятие", sword.getDescription());
        assertEquals(500000, sword.getPower());
    }

    @Test
    void shouldCombineDecorators() {
        Item sword = new CursedItemDecorator(
                new EnchantedItemDecorator(
                        new BasicItem("Винтовка", 1000000)
                )
        );

        assertEquals(
                "Винтовка Зачарование Проклятие",
                sword.getDescription()
        );
        assertEquals(1500000, sword.getPower());
    }

    @Test
    void shouldNotAllowNegativePower() {
        Item sword = new CursedItemDecorator(
                new BasicItem("Лук", 2)
        );

        assertEquals(0, sword.getPower());
    }
}