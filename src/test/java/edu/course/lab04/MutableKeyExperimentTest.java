package edu.course.lab04;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;


class MutableKeyExperimentTest {

    private static final class MutableKey {
        private String code; 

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
        assertEquals("value", map.get(key)); 

        key.setCode("after");

        assertNull(map.get(key));
        assertFalse(map.containsKey(key));

        assertNull(map.get(new MutableKey("before")));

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
