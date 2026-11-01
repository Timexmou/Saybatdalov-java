package edu.course.lab03;

public class ProjectTask {
    private final String title;
    private final int estimatedHours;
    private final int statusOrder;
    private final int daysUntilDeadline;

    public ProjectTask(String title, int estimatedHours, int statusOrder, int daysUntilDeadline) {
        this.title = title;
        this.estimatedHours = estimatedHours;
        this.statusOrder = statusOrder;
        this.daysUntilDeadline = daysUntilDeadline;
    }

    public String getTitle() {
        return title;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public int getStatusOrder() {
        return statusOrder;
    }

    public int getDaysUntilDeadline() {
        return daysUntilDeadline;
    }
}