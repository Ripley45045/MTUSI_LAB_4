package edu.course.lab04;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class IssueRegistryTest {

    private static ProjectTask task(String id, String title) {
        return new ProjectTask(id, title, TaskStatus.NEW, 4);
    }

    @Test
    void newRegistryIsEmpty() {
        assertEquals(0, new IssueRegistry().size());
    }

    @Test
    void twoEqualKeyInstancesFindTheSameValue() {
        IssueRegistry registry = new IssueRegistry();
        ProjectTask task = task("T-1", "Release");
        registry.put(new IssueId("PRJ", 1), task);

        ProjectTask found = registry.get(new IssueId("PRJ", 1));

        assertSame(task, found);
    }

    @Test
    void putWithEqualKeyReplacesValueAndKeepsSize() {
        IssueRegistry registry = new IssueRegistry();
        ProjectTask first = task("T-1", "First");
        ProjectTask second = task("T-1", "Second");

        assertNull(registry.put(new IssueId("PRJ", 1), first));
        ProjectTask previous = registry.put(new IssueId("PRJ", 1), second);

        assertSame(first, previous);
        assertEquals(1, registry.size());
        assertSame(second, registry.get(new IssueId("PRJ", 1)));
    }

    @Test
    void differentKeysAreStoredSeparately() {
        IssueRegistry registry = new IssueRegistry();
        registry.put(new IssueId("PRJ", 1), task("T-1", "A"));
        registry.put(new IssueId("PRJ", 2), task("T-2", "B"));

        assertEquals(2, registry.size());
        assertEquals("A", registry.get(new IssueId("PRJ", 1)).getTitle());
        assertEquals("B", registry.get(new IssueId("PRJ", 2)).getTitle());
    }

    @Test
    void getReturnsNullForMissingKey() {
        assertNull(new IssueRegistry().get(new IssueId("PRJ", 99)));
    }

    @Test
    void removeDeletesValueAndReturnsIt() {
        IssueRegistry registry = new IssueRegistry();
        ProjectTask task = task("T-1", "A");
        registry.put(new IssueId("PRJ", 1), task);

        assertSame(task, registry.remove(new IssueId("PRJ", 1)));
        assertEquals(0, registry.size());
        assertNull(registry.get(new IssueId("PRJ", 1)));
    }

    @Test
    void removeOfMissingKeyReturnsNullAndChangesNothing() {
        IssueRegistry registry = new IssueRegistry();
        registry.put(new IssueId("PRJ", 1), task("T-1", "A"));

        assertNull(registry.remove(new IssueId("PRJ", 2)));
        assertEquals(1, registry.size());
    }

    @Test
    void containsKeyUsesLogicalEquality() {
        IssueRegistry registry = new IssueRegistry();
        registry.put(new IssueId("PRJ", 1), task("T-1", "A"));

        assertTrue(registry.containsKey(new IssueId("PRJ", 1)));
        assertFalse(registry.containsKey(new IssueId("PRJ", 2)));
    }

    @Test
    void rejectsNullKeyAndNullValue() {
        IssueRegistry registry = new IssueRegistry();

        assertThrows(IllegalArgumentException.class, () -> registry.put(null, task("T-1", "A")));
        assertThrows(IllegalArgumentException.class, () -> registry.put(new IssueId("PRJ", 1), null));
        assertThrows(IllegalArgumentException.class, () -> registry.get(null));
    }

    /**
     * Реальная коллизия: у строк "Aa" и "BB" одинаковый hashCode (2112),
     * поэтому у IssueId("Aa", 5) и IssueId("BB", 5) совпадают хеш-коды,
     * но ключи не равны.
     */
    @Test
    void unequalKeysWithSameHashCodeKeepDifferentValues() {
        IssueId first = new IssueId("Aa", 5);
        IssueId second = new IssueId("BB", 5);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, second);

        IssueRegistry registry = new IssueRegistry();
        ProjectTask a = task("T-1", "A");
        ProjectTask b = task("T-2", "B");
        registry.put(first, a);
        registry.put(second, b);

        assertEquals(2, registry.size());
        assertSame(a, registry.get(new IssueId("Aa", 5)));
        assertSame(b, registry.get(new IssueId("BB", 5)));
    }
}
