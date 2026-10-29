package edu.course.lab03;

public class ProjectTask {
    private final String title;
    private final int estimatedHours; // Трудоемкость (в часах)
    private final int statusOrder;    // Порядок статуса (например: 1 - NEW, 2 - IN_PROGRESS, 3 - BLOCKED)
    private final int daysUntilDeadline; // Дней до дедлайна (для доп. части)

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