package ch07.identity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class BlockPositionTest {
    private final BlockPosition position = new BlockPosition(3, 7);

    @Test
    void samePlaceMeansEqualWithSameHash() {
        BlockPosition twin = new BlockPosition(3, 7);
        assertEquals(position, twin);
        assertEquals(position.hashCode(), twin.hashCode());
    }

    @Test
    void differentPlaceNullAndOtherTypesAreNotEqual() {
        assertNotEquals(position, new BlockPosition(7, 3));
        assertNotEquals(null, position);
        assertNotEquals("(3, 7)", position);
    }
}
