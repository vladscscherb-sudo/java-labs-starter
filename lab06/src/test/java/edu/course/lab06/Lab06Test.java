package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class Lab06Test {

    @Test
    void boxWorksWithString() {
        Box<String> box = new Box<>("Hello");
        assertEquals("Hello", box.get());
        box.set("World");
        assertEquals("World", box.get());
    }

    @Test
    void boxWorksWithInteger() {
        Box<Integer> box = new Box<>(123);
        assertEquals(123, box.get());
    }

    @Test
    void stackPushesAndPops() {
        Stack<String> stack = new Stack<>();
        assertTrue(stack.isEmpty());

        stack.push("First");
        stack.push("Second");

        assertEquals(2, stack.size());
        assertEquals("Second", stack.peek());
        assertEquals("Second", stack.pop());
        assertEquals("First", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void stackThrowsOnEmpty() {
        Stack<Integer> stack = new Stack<>();
        assertThrows(NoSuchElementException.class, stack::pop);
        assertThrows(NoSuchElementException.class, stack::peek);
    }

    @Test
    void stackThrowsOnNull() {
        Stack<String> stack = new Stack<>();
        assertThrows(IllegalArgumentException.class, () -> stack.push(null));
    }

    @Test
    void analyticsWorksCorrectly() {
        TaskAnalytics analytics = new TaskAnalytics();

        ProjectTask t1 = new ProjectTask("T-2", "Task A", "backend", 5, TaskStatus.READY);
        ProjectTask t2 = new ProjectTask("T-1", "Task B", "backend", 5, TaskStatus.DONE);
        ProjectTask t3 = new ProjectTask("T-3", "Task C", "frontend", 2, TaskStatus.READY);

        List<ProjectTask> tasks = Arrays.asList(t1, t2, t3);

        Set<String> categories = analytics.getUniqueCategories(tasks);
        assertEquals(2, categories.size()); // backend и frontend
        assertTrue(categories.contains("backend"));

        assertEquals(2, analytics.countByStatus(tasks).get(TaskStatus.READY));
        assertEquals(1, analytics.countByStatus(tasks).get(TaskStatus.DONE));

        List<ProjectTask> sorted = analytics.sortTasks(tasks);
        assertEquals("T-3", sorted.get(0).getId());
        assertEquals("T-1", sorted.get(1).getId());
        assertEquals("T-2", sorted.get(2).getId());
    }
}