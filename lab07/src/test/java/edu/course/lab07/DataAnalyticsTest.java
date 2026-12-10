package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {

    private final DataAnalytics analytics = new DataAnalytics();

    private List<ProjectTask> getTestTasks() {
        return Arrays.asList(
                new ProjectTask("T-2", "Task B", "backend", 5, TaskStatus.READY),
                new ProjectTask("T-1", "Task A", "backend", 5, TaskStatus.DONE),
                new ProjectTask("T-3", "Task C", "frontend", 2, TaskStatus.READY),
                new ProjectTask("T-4", "Task D", "Frontend ", 8, TaskStatus.IN_PROGRESS)
        );
    }

    @Test
    void filterByStatus_ReturnsCorrectList() {
        List<ProjectTask> tasks = getTestTasks();
        List<ProjectTask> result = analytics.filterByStatus(tasks, TaskStatus.READY);

        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(t -> t.getStatus() == TaskStatus.READY));
    }

    @Test
    void filterByStatus_EmptyResult() {
        List<ProjectTask> tasks = getTestTasks();
        List<ProjectTask> result = analytics.filterByStatus(tasks, TaskStatus.DONE);
        assertEquals(1, result.size());
    }

    @Test
    void getNormalizedCategories_ReturnsUniqueSorted() {
        List<ProjectTask> tasks = getTestTasks();
        List<String> result = analytics.getNormalizedCategories(tasks);

        assertEquals(Arrays.asList("backend", "frontend"), result);
    }

    @Test
    void countByCategory_ReturnsCorrectMap() {
        List<ProjectTask> tasks = getTestTasks();
        Map<String, Long> result = analytics.countByCategory(tasks);

        assertEquals(2L, result.get("backend"));
        assertEquals(1L, result.get("frontend"));
        assertEquals(1L, result.get("Frontend "));
    }

    @Test
    void findWithMaxHours_ReturnsOptionalWithTask() {
        List<ProjectTask> tasks = getTestTasks();
        Optional<ProjectTask> result = analytics.findWithMaxHours(tasks);

        assertTrue(result.isPresent());
        assertEquals("T-4", result.get().getId());
    }

    @Test
    void findWithMaxHours_EmptyListReturnsEmptyOptional() {
        List<ProjectTask> emptyList = Collections.emptyList();
        Optional<ProjectTask> result = analytics.findWithMaxHours(emptyList);

        assertFalse(result.isPresent());
    }

    @Test
    void sortByHoursAndId_ReturnsSortedList() {
        List<ProjectTask> tasks = getTestTasks();
        List<ProjectTask> result = analytics.sortByHoursAndId(tasks);

        assertEquals("T-3", result.get(0).getId());
        assertEquals("T-1", result.get(1).getId());
        assertEquals("T-2", result.get(2).getId());
        assertEquals("T-4", result.get(3).getId());
    }
}