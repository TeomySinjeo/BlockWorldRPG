package rpg.structural.proxy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProxyTest {

    @Test
    void shouldSaveGameWhenAccessIsGranted() {
        SaveService realService = new RealSaveService();
        SaveService proxy = new SaveServiceProxy(realService, true);

        String result = proxy.saveGame("Новый мир");

        assertEquals("Мир сохранен: Новый мир", result);
    }

    @Test
    void shouldDenySavingWhenAccessIsNotGranted() {
        SaveService realService = new RealSaveService();
        SaveService proxy = new SaveServiceProxy(realService, false);

        String result = proxy.saveGame("Новый мир");

        assertEquals("У вас нет прав", result);
    }

    @Test
    void shouldAllowMultipleSaves() {
        SaveService proxy = new SaveServiceProxy(
                new RealSaveService(), true
        );

        assertEquals("Мир сохранен: Новый мир", proxy.saveGame("Новый мир"));
        assertEquals("Мир сохранен: Новый мир 1", proxy.saveGame("Новый мир 1"));
    }
}