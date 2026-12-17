package ch07.practice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ShieldedSkeletonTest {
    private ShieldedSkeleton skeleton;

    @BeforeEach
    void giveShieldForTwoHits() {
        skeleton = new ShieldedSkeleton(3, 2);
    }

    @Test
    void shieldStopsTheFirstTwoHits() {
        skeleton.takeDamage(5);
        skeleton.takeDamage(5);
        assertEquals(15, skeleton.getHealth());
    }

    @Test
    void thirdHitReachesTheBody() {
        skeleton.takeDamage(5);
        skeleton.takeDamage(5);
        skeleton.takeDamage(5);
        assertEquals(10, skeleton.getHealth());
    }
}
