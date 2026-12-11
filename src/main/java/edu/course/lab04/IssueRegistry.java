package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

/**
 * Реестр задач. Использует HashMap через композицию (поле), а не наследование:
 */
public class IssueRegistry {
    private final Map<IssueId, ProjectTask> tasks = new HashMap<>();


    public ProjectTask put(IssueId id, ProjectTask task) {
        requireNotNull(id, "id");
        requireNotNull(task, "task");
        return tasks.put(id, task);
    }


    public ProjectTask get(IssueId id) {
        requireNotNull(id, "id");
        return tasks.get(id);
    }


    public ProjectTask remove(IssueId id) {
        requireNotNull(id, "id");
        return tasks.remove(id);
    }

    public boolean containsKey(IssueId id) {
        requireNotNull(id, "id");
        return tasks.containsKey(id);
    }

    public int size() {
        return tasks.size();
    }

    private static void requireNotNull(Object value, String name) {
        if (value == null) {
            throw new IllegalArgumentException(name + " must not be null");
        }
    }
}
