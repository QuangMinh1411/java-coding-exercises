package month2_oop_errors.week7.wednesday;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BookTagsTest {
    @Test
    void copiesSourceListAtConstruction() {
        List<String> source = new ArrayList<>(List.of("java"));
        BookTags bookTags = new BookTags("B1", source);

        source.add("sql");

        assertEquals("B1", bookTags.getId());
        assertEquals(List.of("java"), bookTags.getTag());
    }

    @Test
    void modifyingGetterCopyDoesNotChangeObject() {
        BookTags bookTags = new BookTags("B1", List.of("java"));
        List<String> copy = bookTags.getTag();

        copy.add("sql");
        copy.set(0, "python");
        copy.remove("sql");

        assertEquals(List.of("python"), copy);
        assertEquals(List.of("java"), bookTags.getTag());
    }

    @Test
    void rejectsNullTagList() {
        assertThrows(NullPointerException.class, () -> new BookTags("B1", null));
    }

    @Test
    void rejectsNullTagElement() {
        assertThrows(NullPointerException.class,
                () -> new BookTags("B1", Arrays.asList("java", null)));
    }

    @Test
    void acceptsEmptyTagList() {
        assertEquals(List.of(), new BookTags("B1", List.of()).getTag());
    }
}
