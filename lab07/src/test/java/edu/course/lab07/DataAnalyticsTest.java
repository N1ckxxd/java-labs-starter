package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {

    private final List<Task> tasks = List.of(
            new Task("T-2", "backend", 10, "NEW"),
            new Task("T-1", "frontend", 5, "NEW"),
            new Task("T-3", "backend", 5, "DONE")
    );

    private final DataAnalytics analytics = new DataAnalytics();

    @Test
    void testFilterByStatus() {
        List<Task> result = analytics.filterByStatus(tasks, "NEW");
        assertEquals(2, result.size());
    }

    @Test
    void testSortedCategories() {
        List<String> result = analytics.sortedCategories(tasks);
        assertEquals(List.of("backend", "frontend"), result);
    }

    @Test
    void testCountByCategory() {
        Map<String, Long> result = analytics.countByCategory(tasks);
        assertEquals(2L, result.get("backend"));
        assertEquals(1L, result.get("frontend"));
    }

    @Test
    void testMaxEstimatedHours() {
        Optional<Task> result = analytics.maxEstimatedHours(tasks);
        assertTrue(result.isPresent());
        assertEquals("T-2", result.get().getId());
    }

    @Test
    void testSortByHoursAndId() {
        List<Task> result = analytics.sortByHoursAndId(tasks);
        assertEquals("T-1", result.get(0).getId());
        assertEquals("T-3", result.get(1).getId());
        assertEquals("T-2", result.get(2).getId());
    }

    @Test
    void testOriginalListNotModified() {
        List<Task> copy = List.copyOf(tasks);
        analytics.sortByHoursAndId(tasks);
        assertEquals(copy, tasks);
    }
}