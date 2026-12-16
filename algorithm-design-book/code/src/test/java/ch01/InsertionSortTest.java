package ch01;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class InsertionSortTest {
    @Test
    void agreesWithLibrarySort() {
        Random random = new Random(1);
        for (int n = 0; n < 50; n++) {
            int[] actual = random.ints(n, -20, 20).toArray();
            int[] expected = actual.clone();
            Arrays.sort(expected);
            InsertionSort.sort(actual);
            assertArrayEquals(expected, actual);
        }
    }
}
