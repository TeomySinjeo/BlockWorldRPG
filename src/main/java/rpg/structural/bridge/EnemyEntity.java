package rpg.structural.bridge;

public class EnemyEntity extends GameEntity {

    public EnemyEntity(String name, int health, Renderer renderer) {
        super(name, health, renderer);
    }

    @Override
    public String getEntityType() {
        return "Враждебный моб";
    }
}