package edu.course.lab04;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class IssueIdTest {

    @Test
    void equalKeysFromDifferentInstances() {
        IssueId a = new IssueId("PRJ", 7);
        IssueId b = new IssueId("PRJ", 7);

        assertNotSame(a, b);
        assertEquals(a, b);
    }

    @Test
    void equalKeysHaveEqualHashCodes() {
        assertEquals(new IssueId("PRJ", 7).hashCode(), new IssueId("PRJ", 7).hashCode());
    }

    @Test
    void differentNumberMeansDifferentKey() {
        assertNotEquals(new IssueId("PRJ", 7), new IssueId("PRJ", 8));
    }

    @Test
    void differentProjectMeansDifferentKey() {
        assertNotEquals(new IssueId("PRJ", 7), new IssueId("OTHER", 7));
    }

    @Test
    void equalsIsReflexiveSymmetricAndTransitive() {
        IssueId a = new IssueId("PRJ", 1);
        IssueId b = new IssueId("PRJ", 1);
        IssueId c = new IssueId("PRJ", 1);

        assertTrue(a.equals(a));
        assertTrue(a.equals(b) && b.equals(a));
        assertTrue(a.equals(b) && b.equals(c) && a.equals(c));
    }

    @Test
    void comparisonWithNullReturnsFalse() {
        assertFalse(new IssueId("PRJ", 1).equals(null));
    }

    @Test
    void comparisonWithObjectOfAnotherTypeReturnsFalse() {
        assertFalse(new IssueId("PRJ", 1).equals("PRJ-1"));
        assertFalse(new IssueId("PRJ", 1).equals(Integer.valueOf(1)));
    }

    @Test
    void rejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> new IssueId(null, 1));
        assertThrows(IllegalArgumentException.class, () -> new IssueId("  ", 1));
        assertThrows(IllegalArgumentException.class, () -> new IssueId("PRJ", 0));
        assertThrows(IllegalArgumentException.class, () -> new IssueId("PRJ", -5));
    }

    @Test
    void toStringShowsCodeAndNumber() {
        assertEquals("PRJ-7", new IssueId("PRJ", 7).toString());
    }
}
