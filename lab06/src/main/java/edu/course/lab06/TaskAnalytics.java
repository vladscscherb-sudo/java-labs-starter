package edu.course.lab06;

import java.util.*;

public class TaskAnalytics {

    public Map<TaskStatus, Integer> countByStatus(List<ProjectTask> tasks) {
        Map<TaskStatus, Integer> counts = new HashMap<>();
        for (ProjectTask task : tasks) {
            TaskStatus status = task.getStatus();
            int current = counts.getOrDefault(status, 0);
            counts.put(status, current + 1);
        }
        return counts;
    }

    public Set<String> getUniqueCategories(List<ProjectTask> tasks) {
        Set<String> categories = new HashSet<>();
        for (ProjectTask task : tasks) {
            categories.add(task.getCategory());
        }
        return categories;
    }

    public List<ProjectTask> sortTasks(List<ProjectTask> tasks) {
        List<ProjectTask> sorted = new ArrayList<>(tasks);

        sorted.sort(new Comparator<ProjectTask>() {
            @Override
            public int compare(ProjectTask t1, ProjectTask t2) {
                int hourCompare = Integer.compare(t1.getEstimatedHours(), t2.getEstimatedHours());
                if (hourCompare != 0) {
                    return hourCompare;
                }
                return t1.getId().compareTo(t2.getId());
            }
        });
        return sorted;
    }
}