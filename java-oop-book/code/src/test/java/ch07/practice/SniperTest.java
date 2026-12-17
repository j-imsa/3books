package ch07.practice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ch07.game.Mob;
import ch07.game.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SniperTest {
    private Player player;

    @BeforeEach
    void startNewNight() {
        player = new Player("Sara", 40);
    }

    @Test
    void shootsOnceOnTheFirstTwoTurns() {
        Mob sniper = new Sniper(10);
        sniper.takeTurn(player);
        assertEquals(36, player.getHealth());
        sniper.takeTurn(player);
        assertEquals(32, player.getHealth());
    }

    @Test
    void shootsTwiceOnEveryThirdTurn() {
        Mob sniper = new Sniper(10);
        for (int turn = 1; turn <= 6; turn++) {
            sniper.takeTurn(player);
        }
        assertEquals(8, player.getHealth());
    }

    @Test
    void cannotShootWithoutArrows() {
        Mob sniper = new Sniper(2);
        for (int turn = 1; turn <= 6; turn++) {
            sniper.takeTurn(player);
        }
        assertEquals(32, player.getHealth());
    }
}
