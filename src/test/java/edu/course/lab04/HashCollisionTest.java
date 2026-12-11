package edu.course.lab04;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

/**
 * Эксперимент: намеренная коллизия. Коллизия (одинаковый hashCode) —
 * не равенство: HashMap после сравнения хешей вызывает equals.
 */
class HashCollisionTest {

    /** Учебный ключ: hashCode у всех экземпляров одинаков, equals — по имени. */
    private static final class CollidingKey {
        private final String name;

        CollidingKey(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            return name.equals(((CollidingKey) o).name);
        }

        @Override
        public int hashCode() {
            return 42; // намеренно: все ключи в одном «ведре»
        }
    }

    @Test
    void unequalKeysWithSameHashCodeStoreDifferentValues() {
        CollidingKey a = new CollidingKey("a");
        CollidingKey b = new CollidingKey("b");
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, b);

        Map<CollidingKey, String> map = new HashMap<>();
        map.put(a, "first");
        map.put(b, "second");

        assertEquals(2, map.size());
        assertEquals("first", map.get(new CollidingKey("a")));
        assertEquals("second", map.get(new CollidingKey("b")));
    }

    @Test
    void manyCollidingKeysAreAllStillFound() {
        Map<CollidingKey, Integer> map = new HashMap<>();
        for (int i = 0; i < 100; i++) {
            map.put(new CollidingKey("k" + i), i);
        }

        assertEquals(100, map.size());
        for (int i = 0; i < 100; i++) {
            assertEquals(i, map.get(new CollidingKey("k" + i)).intValue());
        }
        assertFalse(map.containsKey(new CollidingKey("missing")));
    }

    @Test
    void equalKeysWithCollidingHashStillReplaceValue() {
        Map<CollidingKey, String> map = new HashMap<>();
        map.put(new CollidingKey("a"), "old");
        map.put(new CollidingKey("a"), "new");

        assertEquals(1, map.size());
        assertEquals("new", map.get(new CollidingKey("a")));
    }
}
