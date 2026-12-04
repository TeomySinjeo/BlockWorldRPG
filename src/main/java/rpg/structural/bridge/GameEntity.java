package rpg.structural.bridge;

import java.util.Objects;

public abstract class GameEntity {
    private final String name;
    private int health;
    private final Renderer renderer;

    protected GameEntity(String name, int health, Renderer renderer) {
        this.name = Objects.requireNonNull(name);
        if (health < 0) {
            throw new IllegalArgumentException("Здоровье должно быть больше 0, иначе вы мертвы");
        }
        this.health = health;
        this.renderer = Objects.requireNonNull(renderer);
    }

    public abstract String getEntityType();

    public String render() {
        return renderer.render(getEntityType(), name, health);
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Дамаг должен быть больше 0 иначе урон не проходит");
        }
        health = Math.max(0, health - damage);
    }
}
