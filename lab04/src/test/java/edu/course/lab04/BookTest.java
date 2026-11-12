package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void valueFoundByLogicallyEqualBook() {
        Book key1 = new Book("978-3-16-148410-0", "Effective Java");
        Book key2 = new Book("978-3-16-148410-0", "Другое издание"); // тот же ISBN

        Map<Book, String> shelf = new HashMap<>();
        shelf.put(key1, "полка A");

        assertEquals("полка A", shelf.get(key2));
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book a = new Book("111", "A");
        Book b = new Book("222", "B");
        assertNotEquals(a, b);
    }
}