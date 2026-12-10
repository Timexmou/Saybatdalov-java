package edu.course.lab07;

import java.util.Comparator;
import java.util.List;

public final class PrepStream {

    private PrepStream() {
    }

    public static List<String> transform(List<String> source) {
        return source.stream()
                .filter(s -> !s.isEmpty())
                .map(String::toUpperCase)
                .sorted(Comparator
                        .comparingInt(String::length)
                        .thenComparing(Comparator.naturalOrder()))
                .toList();
    }
}