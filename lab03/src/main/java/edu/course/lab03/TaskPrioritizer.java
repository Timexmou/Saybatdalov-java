package edu.course.lab03;

public class TaskPrioritizer {
    private final PriorityPolicy priorityPolicy;

    public TaskPrioritizer(PriorityPolicy priorityPolicy) {
        if (priorityPolicy == null) {
            throw new IllegalArgumentException("PriorityPolicy не может быть null");
        }
        this.priorityPolicy = priorityPolicy;
    }

    public ProjectTask selectMoreUrgent(ProjectTask task1, ProjectTask task2) {
        int p1 = priorityPolicy.calculatePriority(task1);
        int p2 = priorityPolicy.calculatePriority(task2);

        if (p1 >= p2) {
            return task1;
        } else {
            return task2;
        }
    }
}