package rpg.structural.bridge;

public class PlayerEntity extends GameEntity {

    public PlayerEntity(String name, int health, Renderer renderer) {
        super(name, health, renderer);
    }

    @Override
    public String getEntityType() {
        return "Игрок";
    }
}