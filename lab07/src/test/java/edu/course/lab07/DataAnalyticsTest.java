package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {

    private static Task t(String title, String category, TaskStatus status, int effort) {
        return new Task(title, category, status, effort);
    }

    // ---------- 1. filterByStatus ----------

    @Test
    void filter_emptyList_returnsEmpty() {
        assertTrue(DataAnalytics.filterByStatus(List.of(), TaskStatus.NEW).isEmpty());
    }

    @Test
    void filter_singleMatch() {
        List<Task> in = List.of(t("A", "backend", TaskStatus.NEW, 3));
        assertEquals(in, DataAnalytics.filterByStatus(in, TaskStatus.NEW));
        assertTrue(DataAnalytics.filterByStatus(in, TaskStatus.DONE).isEmpty());
    }

    @Test
    void filter_severalStatuses() {
        List<Task> in = List.of(
                t("A", "backend", TaskStatus.NEW, 3),
                t("B", "frontend", TaskStatus.DONE, 5),
                t("C", "backend", TaskStatus.NEW, 1),
                t("D", "qa", TaskStatus.IN_PROGRESS, 2)
        );
        List<Task> newTasks = DataAnalytics.filterByStatus(in, TaskStatus.NEW);
        assertEquals(2, newTasks.size());
        assertEquals(List.of("A", "C"), newTasks.stream().map(Task::title).toList());
    }

    // ---------- 2. sortedCategories ----------

    @Test
    void categories_emptyList() {
        assertTrue(DataAnalytics.sortedCategories(List.of()).isEmpty());
    }

    @Test
    void categories_normalizedDistinctSorted() {
        List<Task> in = List.of(
                t("A", " backend ", TaskStatus.NEW, 1),
                t("B", "Frontend", TaskStatus.NEW, 1),
                t("C", "backend", TaskStatus.DONE, 1),
                t("D", "  ", TaskStatus.NEW, 1)
        );
        assertEquals(List.of("BACKEND", "FRONTEND"),
                DataAnalytics.sortedCategories(in));
    }

    // ---------- 3. countByCategory ----------

    @Test
    void count_empty() {
        assertTrue(DataAnalytics.countByCategory(List.of()).isEmpty());
    }

    @Test
    void count_severalGroups() {
        List<Task> in = List.of(
                t("A", "backend", TaskStatus.NEW, 1),
                t("B", "backend", TaskStatus.DONE, 2),
                t("C", "frontend", TaskStatus.NEW, 3),
                t("D", " QA", TaskStatus.NEW, 4)
        );
        Map<String, Long> result = DataAnalytics.countByCategory(in);
        assertEquals(2L, result.get("BACKEND"));
        assertEquals(1L, result.get("FRONTEND"));
        assertEquals(1L, result.get("QA"));
    }

    // ---------- 4. maxEffortTask ----------

    @Test
    void max_empty_returnsEmptyOptional() {
        Optional<Task> result = DataAnalytics.maxEffortTask(List.of());
        assertTrue(result.isEmpty());
    }

    @Test
    void max_singleElement() {
        Task only = t("A", "backend", TaskStatus.NEW, 7);
        assertEquals(Optional.of(only),
                DataAnalytics.maxEffortTask(List.of(only)));
    }

    @Test
    void max_returnsLargestEffort() {
        Task big = t("B", "backend", TaskStatus.NEW, 13);
        List<Task> in = List.of(
                t("A", "backend", TaskStatus.NEW, 5),
                big,
                t("C", "qa", TaskStatus.NEW, 8)
        );
        assertEquals(Optional.of(big), DataAnalytics.maxEffortTask(in));
    }

    // ---------- 5. sortedByCategoryAndEffort ----------

    @Test
    void sorted_empty() {
        assertTrue(DataAnalytics.sortedByCategoryAndEffort(List.of()).isEmpty());
    }

    @Test
    void sorted_twoKeys_andTieBreak() {
        List<Task> in = List.of(
                t("Z", "backend", TaskStatus.NEW, 3),   // backend, 3
                t("Y", "backend", TaskStatus.NEW, 5),   // backend, 5
                t("X", "backend", TaskStatus.NEW, 5),   // backend, 5 (tie по effort → title)
                t("W", "frontend", TaskStatus.NEW, 1)   // frontend, 1
        );
        List<String> order = DataAnalytics.sortedByCategoryAndEffort(in)
                .stream().map(Task::title).toList();
        // backend: 5 (X), 5 (Y) — по title; затем 3 (Z); затем frontend
        assertEquals(List.of("X", "Y", "Z", "W"), order);
    }

    // ---------- 6. Неизменность входа ----------

    @Test
    void allOperations_doNotMutateInput() {
        List<Task> in = new ArrayList<>(List.of(
                t("A", " backend ", TaskStatus.NEW, 3),
                t("B", "frontend", TaskStatus.DONE, 5)
        ));
        List<Task> copy = new ArrayList<>(in);

        DataAnalytics.filterByStatus(in, TaskStatus.NEW);
        DataAnalytics.sortedCategories(in);
        DataAnalytics.countByCategory(in);
        DataAnalytics.maxEffortTask(in);
        DataAnalytics.sortedByCategoryAndEffort(in);

        assertEquals(copy, in);
    }
}