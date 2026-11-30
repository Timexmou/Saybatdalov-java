package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class TaskAnalytics {

    private TaskAnalytics() {}

    public static Map<String, Integer> countByStatus(List<ProjectTask> tasks) {
        Map<String, Integer> result = new HashMap<>();
        for (ProjectTask task : tasks) {
            result.merge(task.getStatus(), 1, Integer::sum);
        }
        return result;
    }

    public static Set<String> uniqueCategories(List<ProjectTask> tasks) {
        Set<String> result = new LinkedHashSet<>();
        for (ProjectTask task : tasks) {
            result.add(task.getCategory());
        }
        return result;
    }

    public static List<ProjectTask> sortedByEffortAndId(List<ProjectTask> tasks) {
        List<ProjectTask> copy = new ArrayList<>(tasks);
        copy.sort(Comparator
                .comparingInt(ProjectTask::getEffort)
                .thenComparingLong(ProjectTask::getId));
        return copy;
    }

    public static AnalyticsReport buildReport(List<ProjectTask> tasks) {
        return new AnalyticsReport(
                countByStatus(tasks),
                uniqueCategories(tasks),
                sortedByEffortAndId(tasks));
    }

    public record AnalyticsReport(
            Map<String, Integer> countByStatus,
            Set<String> categories,
            List<ProjectTask> sortedByEffortAndId) {}
}