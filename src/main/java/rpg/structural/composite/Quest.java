package rpg.structural.composite;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Quest implements QuestComponent {
    private final String name;
    private final List<QuestComponent> components = new ArrayList<>();

    public Quest(String name) {
        this.name = Objects.requireNonNull(name);
    }

    public void add(QuestComponent component) {
        components.add(Objects.requireNonNull(component));
    }

    public boolean remove(QuestComponent component) {
        return components.remove(component);
    }

    public List<QuestComponent> getComponents() {
        return List.copyOf(components);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void complete() {
        for (QuestComponent component : components) {
            component.complete();
        }
    }

    @Override
    public boolean isCompleted() {
        return !components.isEmpty()
                && components.stream().allMatch(QuestComponent::isCompleted);
    }
}