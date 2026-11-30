package edu.course.lab06;

import java.util.Objects;

public final class ProjectTask {
    private final long id;
    private final String title;
    private final String status;    // например BACKLOG, IN_PROGRESS, DONE
    private final String category;  // например DEV, QA, DOCS
    private final int effort;       // трудоёмкость, человеко-часы

    public ProjectTask(long id, String title, String status, String category, int effort) {
        this.id = id;
        this.title = Objects.requireNonNull(title);
        this.status = Objects.requireNonNull(status);
        this.category = Objects.requireNonNull(category);
        this.effort = effort;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getStatus() { return status; }
    public String getCategory() { return category; }
    public int getEffort() { return effort; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProjectTask other)) return false;
        return id == other.id
                && effort == other.effort
                && title.equals(other.title)
                && status.equals(other.status)
                && category.equals(other.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, status, category, effort);
    }

    @Override
    public String toString() {
        return "ProjectTask{" + id + ", " + title + ", " + status
                + ", " + category + ", effort=" + effort + '}';
    }
}