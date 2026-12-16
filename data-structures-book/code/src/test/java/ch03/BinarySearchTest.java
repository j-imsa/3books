package ch03;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BinarySearchTest {
    private final int[] sorted = {2, 3, 5, 7, 11, 13};

    @Test
    void findsEveryElement() {
        for (int i = 0; i < sorted.length; i++) {
            assertEquals(i, BinarySearch.search(sorted, sorted[i]));
        }
    }

    @Test
    void reportsMissingKeys() {
        for (int key : new int[] {1, 6, 20}) {
            assertEquals(-1, BinarySearch.search(sorted, key));
        }
        assertEquals(-1, BinarySearch.search(new int[0], 1));
    }
}
