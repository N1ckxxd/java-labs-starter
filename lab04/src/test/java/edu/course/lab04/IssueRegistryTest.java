package edu.course.lab04;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IssueRegistryTest {
    @Test
    void testRegistryOperations() {
        IssueRegistry registry = new IssueRegistry();
        IssueId id1 = new IssueId("T-101");
        IssueId id2 = new IssueId("T-101");
        ProjectTask task = new ProjectTask("T-101", "Fix bug", 5);

        registry.add(id1, task);
        assertTrue(registry.contains(id2));
        assertEquals(task, registry.get(id2));
        assertEquals(1, registry.size());

        registry.remove(id2);
        assertFalse(registry.contains(id1));
    }
}