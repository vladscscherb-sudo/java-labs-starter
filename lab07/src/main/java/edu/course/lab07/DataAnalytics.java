package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {

    public List<ProjectTask> filterByStatus(List<ProjectTask> tasks, TaskStatus status) {
        return tasks.stream()
                .filter(task -> task.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<String> getNormalizedCategories(List<ProjectTask> tasks) {
        return tasks.stream()
                .map(task -> task.getCategory().trim().toLowerCase())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public Map<String, Long> countByCategory(List<ProjectTask> tasks) {
        return tasks.stream()
                .collect(Collectors.groupingBy(
                        ProjectTask::getCategory,
                        Collectors.counting()
                ));
    }

    public Optional<ProjectTask> findWithMaxHours(List<ProjectTask> tasks) {
        return tasks.stream()
                .max(Comparator.comparingInt(ProjectTask::getEstimatedHours));
    }

    public List<ProjectTask> sortByHoursAndId(List<ProjectTask> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparingInt(ProjectTask::getEstimatedHours)
                        .thenComparing(ProjectTask::getId))
                .collect(Collectors.toList());
    }
}