package ch07.practice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class ItemTest {
    private final Item sword = new Item("Sword", 2);

    @Test
    void sameNameAndLevelMeansEqual() {
        assertEquals(sword, new Item("Sword", 2));
    }

    @Test
    void equalItemsHaveEqualHashCodes() {
        assertEquals(sword.hashCode(), new Item("Sword", 2).hashCode());
    }

    @Test
    void differentLevelOrNameMeansDifferentItem() {
        assertNotEquals(sword, new Item("Sword", 3));
        assertNotEquals(sword, new Item("Shield", 2));
    }

    @Test
    void neverEqualToNullOrAnotherType() {
        assertNotEquals(null, sword);
        assertNotEquals("Sword (level 2)", sword);
    }

    @Test
    void readsNicelyWhenPrinted() {
        assertEquals("Sword (level 2)", sword.toString());
    }
}
