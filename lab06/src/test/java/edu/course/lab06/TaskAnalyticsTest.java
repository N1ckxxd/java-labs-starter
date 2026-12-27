package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class TaskAnalyticsTest {
    @Test
    void testAnalytics() {
        List<TaskAnalytics.Task> tasks = List.of(
                new TaskAnalytics.Task("T-2", "backend", 10, "NEW"),
                new TaskAnalytics.Task("T-1", "frontend", 5, "NEW"),
                new TaskAnalytics.Task("T-3", "backend", 5, "DONE")
        );
        TaskAnalytics analytics = new TaskAnalytics();

        Map<String, Long> byStatus = analytics.countByStatus(tasks);
        assertEquals(2L, byStatus.get("NEW"));
        assertEquals(1L, byStatus.get("DONE"));

        Set<String> categories = analytics.uniqueCategories(tasks);
        assertEquals(2, categories.size());

        List<TaskAnalytics.Task> sorted = analytics.sortByHoursAndId(tasks);
        assertEquals("T-1", sorted.get(0).getId());
        assertEquals("T-3", sorted.get(1).getId());
        assertEquals("T-2", sorted.get(2).getId());
    }
}