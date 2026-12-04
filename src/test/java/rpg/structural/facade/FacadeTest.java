package rpg.structural.facade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FacadeTest {

    @Test
    void shouldStartGameUsingFacade() {
        GameFacade facade = new GameFacade();

        String result = facade.startGame();

        assertEquals(
                "Мир загрузился\n"
                        + "Игрок присоединился\n"
                        + "Квест начат",
                result
        );
    }

    @Test
    void shouldReturnAllStartupMessages() {
        GameFacade facade = new GameFacade();

        String result = facade.startGame();

        assertTrue(result.contains("Мир загрузился"));
        assertTrue(result.contains("Игрок присоединился"));
        assertTrue(result.contains("Квест начат"));
    }
}