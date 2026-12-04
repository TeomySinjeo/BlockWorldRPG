package rpg.structural.composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompositeTest {

    @Test
    void shouldCompleteSingleTask() {
        QuestTask task = new QuestTask("Найти сундук");

        assertFalse(task.isCompleted());

        task.complete();

        assertTrue(task.isCompleted());
    }

    @Test
    void shouldCompleteAllTasksInQuest() {
        Quest quest = new Quest("Спасти деревню");

        QuestTask task1 = new QuestTask("Найти сундук");
        QuestTask task2 = new QuestTask("Убить разарителя");

        quest.add(task1);
        quest.add(task2);

        assertFalse(quest.isCompleted());

        quest.complete();

        assertTrue(quest.isCompleted());
        assertTrue(task1.isCompleted());
        assertTrue(task2.isCompleted());
    }

    @Test
    void shouldSupportNestedQuests() {
        Quest mainQuest = new Quest("Спасти деревню");
        Quest sideQuest = new Quest("Помочь жителю");

        QuestTask task1 = new QuestTask("Найти 3 зелья");
        QuestTask task2 = new QuestTask("Вернуться к жителю");

        sideQuest.add(task1);
        sideQuest.add(task2);
        mainQuest.add(sideQuest);

        mainQuest.complete();

        assertTrue(mainQuest.isCompleted());
        assertTrue(sideQuest.isCompleted());
        assertTrue(task1.isCompleted());
        assertTrue(task2.isCompleted());
    }

    @Test
    void shouldRemoveTask() {
        Quest quest = new Quest("Тест квеста");
        QuestTask task = new QuestTask("Найти предмета");

        quest.add(task);

        assertTrue(quest.remove(task));
        assertTrue(quest.getComponents().isEmpty());
    }

    @Test
    void shouldNotCompleteEmptyQuest() {
        Quest quest = new Quest("Пустой квест");

        assertFalse(quest.isCompleted());
    }
}