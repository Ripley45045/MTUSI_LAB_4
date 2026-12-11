package edu.course.lab04;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

/** Подготовительная часть лабораторной работы 4. */
class BookTest {

    @Test
    void findsValueByAnotherBookWithSameIsbn() {
        Book stored = new Book("978-0-13-468599-1", "Effective Java");
        Book lookup = new Book("978-0-13-468599-1", "Другое название");
        Map<Book, String> shelf = new HashMap<>();
        shelf.put(stored, "A-12");

        assertNotSame(stored, lookup);
        assertEquals("A-12", shelf.get(lookup));
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book first = new Book("111", "Same title");
        Book second = new Book("222", "Same title");

        assertNotEquals(first, second);
    }

    @Test
    void equalBooksHaveEqualHashCodes() {
        Book first = new Book("111", "A");
        Book second = new Book("111", "B");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void bookIsNotEqualToNullOrOtherType() {
        Book book = new Book("111", "A");

        assertFalse(book.equals(null));
        assertFalse(book.equals("111"));
    }

    @Test
    void rejectsBlankIsbn() {
        assertThrows(IllegalArgumentException.class, () -> new Book(" ", "A"));
        assertThrows(IllegalArgumentException.class, () -> new Book(null, "A"));
    }
}
