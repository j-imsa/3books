package ch07.debate;

import ch07.game.Mob;
import ch07.game.Player;
import ch07.game.Zombie;

class Villager extends Mob {
    Villager() {
        super("Villager", 20, 0);
    }

    @Override
    protected String sound() {
        return "Hmm.";
    }

    @Override
    protected void attack(Player target) {
        throw new UnsupportedOperationException("villagers do not fight");
    }
}

public class VillagerTrap {
    public static void main(String[] args) {
        Player player = new Player("Sara", 20);
        Mob[] mobs = {new Zombie(), new Villager(), new Zombie()};

        for (Mob mob : mobs) {
            mob.takeTurn(player);
        }
    }
}
