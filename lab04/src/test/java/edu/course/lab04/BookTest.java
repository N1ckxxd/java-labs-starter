package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BookTest {
    @Test
    void testHashMapLookupByEqualIsbn() {
        Map<Book, String> library = new HashMap<>();
        Book book1 = new Book("978-3-16-148410-0", "Java Basics");
        library.put(book1, "Shelf A");

        Book book2 = new Book("978-3-16-148410-0", "Another Title");
        assertEquals("Shelf A", library.get(book2));
    }
}