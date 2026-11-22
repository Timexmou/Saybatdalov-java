package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskFileLoaderTest {

    private static final String HEADER =
            "id;title;category;estimatedHours;status";

    @TempDir
    Path tempDir;

    private final TaskFileLoader loader = new TaskFileLoader();

    private Path write(String... lines) throws IOException {
        Path file = tempDir.resolve("tasks.csv");
        Files.write(file, List.of(lines), StandardCharsets.UTF_8);
        return file;
    }

    @Test
    void loadsValidFile() throws IOException {
        Path file = write(
                HEADER,
                "T-101;Prepare release;backend;8;READY",
                "T-102;Write docs;docs;3;IN_PROGRESS"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getErrors().isEmpty());
        assertEquals(2, result.getTasks().size());
        Task first = result.getTasks().get(0);
        assertEquals("T-101", first.getId());
        assertEquals("Prepare release", first.getTitle());
        assertEquals("backend", first.getCategory());
        assertEquals(8, first.getEstimatedHours());
        assertEquals(TaskStatus.READY, first.getStatus());
    }

    @Test
    void loadsCyrillicText() throws IOException {
        Path file = write(
                HEADER,
                "T-201;Подготовить релиз;бэкенд;5;READY"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getErrors().isEmpty());
        assertEquals("Подготовить релиз", result.getTasks().get(0).getTitle());
        assertEquals("бэкенд", result.getTasks().get(0).getCategory());
    }

    @Test
    void reportsEmptyField() throws IOException {
        Path file = write(
                HEADER,
                "T-101;;backend;8;READY"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getTasks().isEmpty());
        assertEquals(1, result.getErrors().size());
        ValidationError err = result.getErrors().get(0);
        assertEquals(2, err.getLineNumber());
        assertEquals("title", err.getField());
    }

    @Test
    void reportsInvalidNumber() throws IOException {
        Path file = write(
                HEADER,
                "T-101;Prepare release;backend;eight;READY"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getTasks().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals("estimatedHours", result.getErrors().get(0).getField());
    }

    @Test
    void reportsUnknownStatus() throws IOException {
        Path file = write(
                HEADER,
                "T-101;Prepare release;backend;8;PENDING"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getTasks().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals("status", result.getErrors().get(0).getField());
    }

    @Test
    void reportsWrongColumnCount() throws IOException {
        Path file = write(
                HEADER,
                "T-101;Prepare release;backend;8"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getTasks().isEmpty());
        assertEquals(1, result.getErrors().size());
    }

    @Test
    void keepsValidAndReportsInvalidTogether() throws IOException {
        Path file = write(
                HEADER,
                "T-101;Prepare release;backend;8;READY",
                "T-102;;backend;4;READY",
                "T-103;Review;backend;NaN;READY",
                "T-104;Write docs;docs;2;DONE"
        );

        LoadResult result = loader.load(file);

        assertEquals(2, result.getTasks().size());
        assertEquals(2, result.getErrors().size());
        assertEquals(3, result.getErrors().get(0).getLineNumber());
        assertEquals(4, result.getErrors().get(1).getLineNumber());
    }

    @Test
    void missingFileThrowsWithCause() {
        Path missing = tempDir.resolve("absent.csv");

        DataLoadingException ex = assertThrows(DataLoadingException.class,
                () -> loader.load(missing));

        assertNotNull(ex.getCause());
        assertTrue(ex.getMessage().contains("absent.csv"));
    }
}