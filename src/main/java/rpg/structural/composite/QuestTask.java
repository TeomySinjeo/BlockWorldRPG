package rpg.structural.composite;

import java.util.Objects;

public class QuestTask implements QuestComponent {
    private final String name;
    private boolean completed;

    public QuestTask(String name) {
        this.name = Objects.requireNonNull(name);
        this.completed = false;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void complete() {
        completed = true;
    }

    @Override
    public boolean isCompleted() {
        return completed;
    }
}