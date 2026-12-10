package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public final class DataAnalytics {

    private DataAnalytics() {
    }

    public static List<Task> filterByStatus(List<Task> tasks, TaskStatus status) {
        return tasks.stream()
                .filter(t -> t.status() == status)
                .toList();
    }

    public static List<String> sortedCategories(List<Task> tasks) {
        return tasks.stream()
                .map(Task::category)
                .filter(c -> c != null && !c.isBlank())
                .map(String::trim)
                .map(String::toUpperCase)
                .distinct()
                .sorted()
                .toList();
    }

    public static Map<String, Long> countByCategory(List<Task> tasks) {
        return tasks.stream()
                .map(t -> t.category().trim().toUpperCase())
                .collect(Collectors.groupingBy(
                        c -> c,
                        Collectors.counting()
                ));
    }

    public static Optional<Task> maxEffortTask(List<Task> tasks) {
        return tasks.stream()
                .max(Comparator.comparingInt(Task::effort));
    }

    public static List<Task> sortedByCategoryAndEffort(List<Task> tasks) {
        Comparator<Task> byCategory = Comparator.comparing(
                t -> t.category().trim().toUpperCase()
        );
        Comparator<Task> byEffortDesc = Comparator.comparingInt(Task::effort).reversed();
        Comparator<Task> byTitle = Comparator.comparing(Task::title);

        return tasks.stream()
                .sorted(byCategory.thenComparing(byEffortDesc).thenComparing(byTitle))
                .toList();
    }
    public static Map<String, Double> averageEffortByCategory(List<Task> tasks) {
        return tasks.stream()
                .map(t -> new java.util.AbstractMap.SimpleEntry<>(
                        t.category().trim().toUpperCase(), t.effort()))
                .collect(Collectors.groupingBy(
                        java.util.Map.Entry::getKey,
                        Collectors.averagingInt(java.util.Map.Entry::getValue)
                ));
    }
}