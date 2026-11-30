package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TaskAnalyticsTest {

    private static List<ProjectTask> sample() {
        return List.of(
                new ProjectTask(1L, "API",        "DONE",        "DEV", 8),
                new ProjectTask(2L, "UI",         "IN_PROGRESS", "DEV", 5),
                new ProjectTask(3L, "Tests",      "IN_PROGRESS", "QA",  5),
                new ProjectTask(4L, "Docs",       "BACKLOG",     "DOCS", 2),
                new ProjectTask(5L, "Refactor",   "DONE",        "DEV", 3)
        );
    }

    @Test
    void countsByStatus() {
        Map<String, Integer> counts = TaskAnalytics.countByStatus(sample());
        assertEquals(2, counts.get("DONE"));
        assertEquals(2, counts.get("IN_PROGRESS"));
        assertEquals(1, counts.get("BACKLOG"));
        assertEquals(3, counts.size());
    }

    @Test
    void uniqueCategoriesHasNoDuplicates() {
        Set<String> categories = TaskAnalytics.uniqueCategories(sample());
        assertEquals(Set.of("DEV", "QA", "DOCS"), categories);
        assertEquals(3, categories.size());
    }

    @Test
    void sortedByEffortThenId() {
        List<ProjectTask> sorted = TaskAnalytics.sortedByEffortAndId(sample());
        long[] ids = sorted.stream().mapToLong(ProjectTask::getId).toArray();
        // effort: 2(Docs/4), 3(Refactor/5), 5(UI/2), 5(Tests/3), 8(API/1)
        assertArrayEquals(new long[]{4, 5, 2, 3, 1}, ids);

        int prevEffort = Integer.MIN_VALUE;
        long prevId = Long.MIN_VALUE;
        for (ProjectTask t : sorted) {
            assertTrue(t.getEffort() > prevEffort
                    || (t.getEffort() == prevEffort && t.getId() >= prevId));
            prevEffort = t.getEffort();
            prevId = t.getId();
        }
    }

    @Test
    void originalListIsNotModified() {
        List<ProjectTask> original = sample();
        List<ProjectTask> snapshot = List.copyOf(original);
        TaskAnalytics.sortedByEffortAndId(original);
        assertEquals(snapshot, original);
    }

    @Test
    void emptyInputProducesEmptyResults() {
        List<ProjectTask> empty = List.of();
        assertTrue(TaskAnalytics.countByStatus(empty).isEmpty());
        assertTrue(TaskAnalytics.uniqueCategories(empty).isEmpty());
        assertTrue(TaskAnalytics.sortedByEffortAndId(empty).isEmpty());
    }
}