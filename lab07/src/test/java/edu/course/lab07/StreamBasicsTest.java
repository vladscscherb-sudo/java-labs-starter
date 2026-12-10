package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class StreamBasicsTest {

    @Test
    void transformListWithStream() {
        List<String> original = new ArrayList<>(Arrays.asList("java", "", "git", "maven", "api"));
        List<String> copyBefore = new ArrayList<>(original);

        List<String> result = original.stream()
                .filter(s -> !s.isEmpty())
                .map(String::toUpperCase)
                .sorted(Comparator.comparingInt(String::length)
                        .thenComparing(Comparator.naturalOrder()))
                .collect(Collectors.toList());

        assertEquals(Arrays.asList("API", "GIT", "JAVA", "MAVEN"), result);

        assertEquals(copyBefore, original);
    }
}