package edu.course.lab04;

import java.util.Objects;

public final class ProjectTask {
    private final String title;
    private final String assignee;

    public ProjectTask(String title, String assignee) {
        this.title = Objects.requireNonNull(title);
        this.assignee = assignee;
    }

    public String getTitle() { return title; }
    public String getAssignee() { return assignee; }

    @Override
    public String toString() {
        return "ProjectTask{title='" + title + "', assignee='" + assignee + "'}";
    }
}