package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class IssueRegistryTest {

    // 1. Два логически равных экземпляра ключа находят одно значение
    @Test
    void equalKeysFindSameValue() {
        IssueRegistry registry = new IssueRegistry();
        ProjectTask task = new ProjectTask("Fix login", "alice");

        registry.put(new IssueId("PROJ", 42), task);

        IssueId another = new IssueId("PROJ", 42); // другой экземпляр
        assertNotSame(new IssueId("PROJ", 42), another); // sanity
        assertEquals(task, registry.get(another).orElseThrow());
    }

    // 2. Повторное добавление с равным ключом заменяет значение и не увеличивает размер
    @Test
    void reinsertWithEqualKeyReplacesValue() {
        IssueRegistry registry = new IssueRegistry();
        registry.put(new IssueId("PROJ", 1), new ProjectTask("old", "alice"));
        int sizeBefore = registry.size();

        ProjectTask fresh = new ProjectTask("new", "bob");
        registry.put(new IssueId("PROJ", 1), fresh);

        assertEquals(sizeBefore, registry.size());
        assertEquals(fresh, registry.get(new IssueId("PROJ", 1)).orElseThrow());
    }

    // 3. Коллизия: разные ключи с одинаковым hashCode сохраняют разные значения
    @Test
    void collisionKeepsDifferentValuesSeparate() {
        IssueRegistry registry = new IssueRegistry();

        IssueId a = new CollidingIssueId("PROJ", 1, 7);
        IssueId b = new CollidingIssueId("PROJ", 2, 7);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, b);

        ProjectTask ta = new ProjectTask("t-a", "alice");
        ProjectTask tb = new ProjectTask("t-b", "bob");

        registry.put(a, ta);
        registry.put(b, tb);

        assertEquals(2, registry.size());
        assertEquals(ta, registry.get(a).orElseThrow());
        assertEquals(tb, registry.get(b).orElseThrow());
    }

    // 4. null и объект другого типа
    @Test
    void equalityWithNullOrOtherType() {
        IssueId id = new IssueId("PROJ", 1);
        assertNotEquals(id, null);
        assertNotEquals(id, "PROJ-1");
        assertNotEquals(id, Integer.valueOf(1));
    }

    // 5. Проблема изменяемого ключа: после изменения поля поиск перестаёт работать
    @Test
    void mutableKeyBreaksLookupAfterMutation() {
        MutableKey key = new MutableKey("PROJ", 1);
        java.util.Map<MutableKey, String> map = new java.util.HashMap<>();
        map.put(key, "value");

        assertEquals("value", map.get(key)); // пока не изменили — работает

        key.setProjectCode("OTHER");         // хеш изменился, бакет «потерял» запись

        assertNull(map.get(key));            // поиск тем же объектом не работает
        assertTrue(map.containsValue("value")); // значение физически там
    }

    // Вспомогательные классы для эксперимента

    /** Ключ с намеренно одинаковым hashCode у разных логических значений. */
    static final class CollidingIssueId extends IssueId {
        private final int fakeHash;
        CollidingIssueId(String projectCode, int number, int fakeHash) {
            super(projectCode, number);
            this.fakeHash = fakeHash;
        }
        @Override public int hashCode() { return fakeHash; }
    }

    /** Намеренно изменяемый «плохой» ключ — только для эксперимента. */
    static final class MutableKey {
        private String projectCode;
        private final int number;
        MutableKey(String projectCode, int number) {
            this.projectCode = projectCode;
            this.number = number;
        }
        void setProjectCode(String c) { this.projectCode = c; }
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            MutableKey k = (MutableKey) o;
            return number == k.number && Objects.equals(projectCode, k.projectCode);
        }
        @Override public int hashCode() { return Objects.hash(projectCode, number); }
    }
}