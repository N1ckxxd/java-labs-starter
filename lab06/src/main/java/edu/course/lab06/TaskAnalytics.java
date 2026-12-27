package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TaskAnalytics {

    public static class Task {
        private final String id;
        private final String category;
        private final int estimatedHours;
        private final String status;

        public Task(String id, String category, int estimatedHours, String status) {
            this.id = id;
            this.category = category;
            this.estimatedHours = estimatedHours;
            this.status = status;
        }

        public String getId() { return id; }
        public String getCategory() { return category; }
        public int getEstimatedHours() { return estimatedHours; }
        public String getStatus() { return status; }
    }

    public Map<String, Long> countByStatus(List<Task> tasks) {
        Map<String, Long> result = new HashMap<>();
        for (Task task : tasks) {
            result.merge(task.getStatus(), 1L, Long::sum);
        }
        return result;
    }

    public Set<String> uniqueCategories(List<Task> tasks) {
        Set<String> categories = new HashSet<>();
        for (Task task : tasks) {
            categories.add(task.getCategory());
        }
        return categories;
    }

    public List<Task> sortByHoursAndId(List<Task> tasks) {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator.comparingInt(Task::getEstimatedHours)
                .thenComparing(Task::getId));
        return sorted;
    }
}