package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SoftwareEngineeringTest {

    private final ProjectTask taskA = new ProjectTask("Task A", 10, 1, 5); // 10 часов, статус 1, дедлайн 5 дней
    private final ProjectTask taskB = new ProjectTask("Task B", 4, 3, 1);  // 4 часа, статус 3, дедлайн 1 день

    @Test
    void testEffortPriorityPolicyCalculatesCorrectly() {
        PriorityPolicy policy = new EffortPriorityPolicy();
        assertEquals(10, policy.calculatePriority(taskA));
        assertEquals(4, policy.calculatePriority(taskB));
    }

    @Test
    void testEffortPriorityPolicySelectsUrgent() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new EffortPriorityPolicy());
        ProjectTask result = prioritizer.selectMoreUrgent(taskA, taskB);
        assertEquals("Task A", result.getTitle());
    }

    @Test
    void testStatusPriorityPolicyCalculatesCorrectly() {
        PriorityPolicy policy = new StatusPriorityPolicy(10);
        assertEquals(10, policy.calculatePriority(taskA));
        assertEquals(30, policy.calculatePriority(taskB));
    }

    @Test
    void testStatusPriorityPolicySelectsUrgent() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new StatusPriorityPolicy(10));
        ProjectTask result = prioritizer.selectMoreUrgent(taskA, taskB);
        assertEquals("Task B", result.getTitle());
    }
}