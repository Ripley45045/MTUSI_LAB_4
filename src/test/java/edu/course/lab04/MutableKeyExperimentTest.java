package edu.course.lab04;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

/**
 * Эксперимент: что происходит, если изменить поле ключа, участвующее в hashCode.
 * Изменяемый ключ существует ТОЛЬКО в этом тесте, в основном коде такого нет.
 */
class MutableKeyExperimentTest {

    private static final class MutableKey {
        private String code; // изменяемое поле, участвует в equals и hashCode

        MutableKey(String code) {
            this.code = code;
        }

        void setCode(String code) {
            this.code = code;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            return code.equals(((MutableKey) o).code);
        }

        @Override
        public int hashCode() {
            return code.hashCode();
        }
    }

    @Test
    void lookupFailsAfterKeyFieldIsChanged() {
        Map<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey("before");
        map.put(key, "value");
        assertEquals("value", map.get(key)); // до изменения всё работает

        key.setCode("after");

        // тот же самый объект больше не находит своё значение:
        assertNull(map.get(key));
        assertFalse(map.containsKey(key));
        // и по «старому» значению тоже: в ведре лежит уже изменённый ключ, equals даёт false
        assertNull(map.get(new MutableKey("before")));
        // запись при этом не исчезла — она «потеряна» внутри карты
        assertEquals(1, map.size());
        assertTrue(map.containsValue("value"));
    }

    @Test
    void putAfterChangeCreatesSecondEntryForSameObject() {
        Map<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey("before");
        map.put(key, "old");

        key.setCode("after");
        map.put(key, "new");

        assertEquals(2, map.size()); // «замена» превратилась в дубликат
    }
}
