package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {

    private final BatchProcessor<Integer, Integer> processor = new BatchProcessor<>();

    @Test
    void emptyInputReturnsEmptyResult() throws Exception {
        List<TaskResult<Integer>> seq = processor.processSequentially(List.of(), x -> x * 2);
        assertTrue(seq.isEmpty());

        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<Integer>> conc = processor.processConcurrently(List.of(), x -> x * 2, executor);
            assertTrue(conc.isEmpty());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void processesMultipleSuccessfully() throws Exception {
        List<Integer> input = List.of(1, 2, 3);
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<Integer>> results =
                    processor.processConcurrently(input, x -> x * 2, executor);

            assertEquals(3, results.size());
            assertTrue(results.stream().allMatch(TaskResult::isSuccess));
            assertEquals(2, results.get(0).value());
            assertEquals(4, results.get(1).value());
            assertEquals(6, results.get(2).value());
            assertEquals(0, results.get(0).index());
            assertEquals(1, results.get(1).index());
            assertEquals(2, results.get(2).index());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void orderIsPreservedForDifferentInputs() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<Integer> input = List.of(100, 1);
            List<TaskResult<Integer>> results =
                    processor.processConcurrently(input, x -> x * 10, executor);

            assertEquals(1000, results.get(0).value());
            assertEquals(10, results.get(1).value());
            assertEquals(0, results.get(0).index());
            assertEquals(1, results.get(1).index());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void oneErrorDoesNotDestroyOtherResults() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<Integer> input = List.of(1, 2, 3);
            List<TaskResult<Integer>> results = processor.processConcurrently(input, x -> {
                if (x == 2) {
                    throw new IllegalStateException("boom");
                }
                return x * 10;
            }, executor);

            assertEquals(3, results.size());

            assertTrue(results.get(0).isSuccess());
            assertEquals(10, results.get(0).value());

            assertFalse(results.get(1).isSuccess());
            assertTrue(results.get(1).error() instanceof IllegalStateException);
            assertNull(results.get(1).value());

            assertTrue(results.get(2).isSuccess());
            assertEquals(30, results.get(2).value());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void inputListIsNotModified() throws Exception {
        List<Integer> input = List.of(1, 2, 3);
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            processor.processConcurrently(input, x -> x + 1, executor);
            assertEquals(List.of(1, 2, 3), input);
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void processSequentiallyProcessesAllAndPreservesOrder() {
        List<Integer> input = List.of(3, 1, 2);
        List<TaskResult<Integer>> results = processor.processSequentially(input, x -> x * 10);

        assertEquals(3, results.size());
        assertEquals(30, results.get(0).value());
        assertEquals(10, results.get(1).value());
        assertEquals(20, results.get(2).value());
        assertEquals(0, results.get(0).index());
        assertEquals(2, results.get(2).index());
    }
}