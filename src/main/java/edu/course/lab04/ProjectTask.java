package edu.course.lab04;

/**
 * Минимальная версия задачи: значение для IssueRegistry.
 * Класс неизменяемый; для сравнения в тестах equals/hashCode учитывают все поля.
 */
public final class ProjectTask {
    private final String id;
    private final String title;
    private final TaskStatus status;
    private final int estimatedHours;

    public ProjectTask(String id, String title, TaskStatus status, int estimatedHours) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be null or blank");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must not be null or blank");
        }
        if (status == null) {
            throw new IllegalArgumentException("status must not be null");
        }
        if (estimatedHours < 0) {
            throw new IllegalArgumentException("estimatedHours must not be negative");
        }
        this.id = id;
        this.title = title;
        this.status = status;
        this.estimatedHours = estimatedHours;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ProjectTask other = (ProjectTask) o;
        return estimatedHours == other.estimatedHours
                && id.equals(other.id)
                && title.equals(other.title)
                && status == other.status;
    }

    @Override
    public int hashCode() {
        int result = id.hashCode();
        result = 31 * result + title.hashCode();
        result = 31 * result + status.hashCode();
        result = 31 * result + estimatedHours;
        return result;
    }

    @Override
    public String toString() {
        return "ProjectTask{id=" + id + ", title=" + title + ", status=" + status
                + ", estimatedHours=" + estimatedHours + "}";
    }
}
