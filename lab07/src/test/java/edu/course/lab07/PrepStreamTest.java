package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PrepStreamTest {

    private static List<String> transform(List<String> source) {
        return source.stream()
                .filter(s -> !s.isEmpty())
                .map(String::toUpperCase)
                .sorted(Comparator
                        .comparingInt(String::length)
                        .thenComparing(Comparator.naturalOrder()))
                .toList();
    }

    @Test
    void transformsAndKeepsSourceUnchanged() {
        List<String> source = new ArrayList<>(Arrays.asList("java", "", "git", "maven", "api"));
        List<String> copy = new ArrayList<>(source);

        List<String> result = transform(source);

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(copy, source, "исходный список не должен меняться");
    }
}