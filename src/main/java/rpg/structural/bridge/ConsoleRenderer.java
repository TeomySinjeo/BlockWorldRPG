package rpg.structural.bridge;

public class ConsoleRenderer implements Renderer {

    @Override
    public String render(String entityType, String name, int health) {
        return entityType + " [" + name + "] - HP: " + health;
    }
}