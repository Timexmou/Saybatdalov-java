package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsAverageTest {

    private static Task t(String title, String category, TaskStatus status, int effort) {
        return new Task(title, category, status, effort);
    }

    @Test
    void average_empty() {
        assertTrue(DataAnalytics.averageEffortByCategory(List.of()).isEmpty());
    }

    @Test
    void average_singleGroup() {
        List<Task> in = List.of(
                t("A", "backend", TaskStatus.NEW, 2),
                t("B", "backend", TaskStatus.DONE, 4)
        );
        Map<String, Double> avg = DataAnalytics.averageEffortByCategory(in);
        assertEquals(1, avg.size());
        assertEquals(3.0, avg.get("BACKEND"), 1e-9);
    }

    @Test
    void average_severalGroups_andNormalization() {
        List<Task> in = List.of(
                t("A", " backend ", TaskStatus.NEW, 2),
                t("B", "Backend", TaskStatus.DONE, 4),
                t("C", "frontend", TaskStatus.NEW, 9)
        );
        Map<String, Double> avg = DataAnalytics.averageEffortByCategory(in);
        assertEquals(2, avg.size());
        assertEquals(3.0, avg.get("BACKEND"), 1e-9);
        assertEquals(9.0, avg.get("FRONTEND"), 1e-9);
    }

    @Test
    void average_doesNotMutateInput() {
        List<Task> in = List.of(
                t("A", "backend", TaskStatus.NEW, 2),
                t("B", "frontend", TaskStatus.DONE, 4)
        );
        List<Task> copy = List.copyOf(in);
        DataAnalytics.averageEffortByCategory(in);
        assertEquals(copy, in);
    }
}