package edu.course.lab02;

public class ProjectTask {
    public static final String STATUS1 = "TODO";
    public static final String STATUS2 = "IN_PROGRESS";
    public static final String STATUS3 = "DONE";

    private final String id;
    private String title;
    private String status;
    private int estimatedHours;

    public ProjectTask(String id, String title, String status, int estimatedHours) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Не может быть пустым!");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Не может быть пустым!");
        }
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Не может быть пустым!");
        }
        if (estimatedHours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть больше 0!");
        }

        this.id = id;
        this.title = title;
        this.status = status;
        this.estimatedHours = estimatedHours;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getStatus() { return status; }
    public int getEstimatedHours() { return estimatedHours; }

    public void changeStatus(String newStatus) {
        if (newStatus == null || newStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Не может быть пустым!");
        }
        this.status = newStatus;
    }

    public boolean isCompleted() {
        return STATUS3.equalsIgnoreCase(this.status);
    }

    public void increaseEstimate(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Прибавленные часы должны быть положительными!");
        }
        this.estimatedHours += hours;
    }
}