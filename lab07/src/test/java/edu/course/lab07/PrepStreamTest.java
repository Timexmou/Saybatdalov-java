package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PrepStreamTest {

    @Test
    void transformsAndKeepsSourceUnchanged() {
        List<String> source = new ArrayList<>(Arrays.asList("java", "", "git", "maven", "api"));
        List<String> copy = new ArrayList<>(source);

        List<String> result = PrepStream.transform(source);

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(copy, source, "исходный список не должен меняться");
    }
}