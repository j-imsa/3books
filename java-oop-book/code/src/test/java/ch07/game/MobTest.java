package ch07.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MobTest {
    private Player player;

    @BeforeEach
    void startNewNight() {
        player = new Player("Sara", 40);
    }

    @Test
    void healthNeverDropsBelowZero() {
        Mob zombie = new Zombie();
        zombie.takeDamage(500);
        assertEquals(0, zombie.getHealth());
    }

    @Test
    void deadMobDoesNotAttack() {
        Mob zombie = new Zombie();
        zombie.takeDamage(20);
        zombie.takeTurn(player);
        assertEquals(40, player.getHealth());
    }

    @Test
    void armorAbsorbsDamageUntilItBreaks() {
        Mob zombie = new ArmoredZombie(8);
        zombie.takeDamage(6);
        assertEquals(20, zombie.getHealth());
        zombie.takeDamage(6);
        assertEquals(16, zombie.getHealth());
    }

    @Test
    void skeletonStopsHurtingWithoutArrows() {
        Mob skeleton = new Skeleton(1);
        skeleton.takeTurn(player);
        skeleton.takeTurn(player);
        assertEquals(36, player.getHealth());
    }

    @Test
    void bomberExplodesOnThirdTurnAndDies() {
        Mob bomber = new Bomber();
        bomber.takeTurn(player);
        bomber.takeTurn(player);
        assertEquals(40, player.getHealth());
        bomber.takeTurn(player);
        assertEquals(28, player.getHealth());
        assertFalse(bomber.isAlive());
    }
}
