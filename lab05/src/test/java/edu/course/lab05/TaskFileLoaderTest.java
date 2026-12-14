package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class TaskFileLoaderTest {

    @Test
    void testValidFile(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("tasks.csv");
        Files.writeString(file, "id;title;category;estimatedHours;status\nT-101;Prepare release;backend;8;READY");

        TaskFileLoader loader = new TaskFileLoader();
        LoadResult result = loader.load(file);

        assertEquals(1, result.getTasks().size());
        assertTrue(result.getErrors().isEmpty());
    }

    @Test
    void testMissingFile() {
        TaskFileLoader loader = new TaskFileLoader();
        assertThrows(DataLoadingException.class, () -> loader.load(Path.of("nonexistent.csv")));
    }
}