package edu.course.lab03;

public class StatusPriorityPolicy implements PriorityPolicy {
    private final int weight;

    public StatusPriorityPolicy(int weight) {
        this.weight = weight;
    }

    @Override
    public int calculatePriority(ProjectTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Task не может быть null");
        }
        return task.getStatusOrder() * weight;
    }
}