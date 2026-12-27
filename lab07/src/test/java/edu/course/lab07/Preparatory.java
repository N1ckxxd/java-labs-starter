package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.stream.Collectors;
import static org.junit.jupiter.api.Assertions.*;

class PreparatoryTest {

    @Test
    void testStringPipeline() {
        List<String> source = List.of("java", "", "git", "maven", "api");

        List<String> result = source.stream()
                .filter(s -> !s.isEmpty())
                .map(String::toUpperCase)
                .sorted((a, b) -> {
                    int cmp = Integer.compare(a.length(), b.length());
                    return cmp != 0 ? cmp : a.compareTo(b);
                })
                .collect(Collectors.toList());

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(5, source.size());
    }
}