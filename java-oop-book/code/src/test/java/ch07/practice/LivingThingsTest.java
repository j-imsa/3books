package ch07.practice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class LivingThingsTest {
    @Test
    void mobCanAttackThePlayer() {
        LivingEntity player = new Player("Sara", 20);
        new Zombie().attack(player);
        assertEquals(17, player.getHealth());
    }

    @Test
    void mobCanAttackAnotherMob() {
        LivingEntity victim = new Zombie();
        new Zombie().attack(victim);
        assertEquals(17, victim.getHealth());
    }

    @Test
    void everyLivingEntityDiesAtZero() {
        LivingEntity[] everyone = {new Player("Sara", 20), new Zombie()};
        for (LivingEntity one : everyone) {
            one.takeDamage(100);
            assertEquals(0, one.getHealth());
            assertFalse(one.isAlive());
        }
    }
}
