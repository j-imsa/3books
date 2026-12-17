package ch07.practice;

import ch07.game.Player;
import ch07.game.Skeleton;

public class Sniper extends Skeleton {
    private int turn = 0;

    public Sniper(int arrows) {
        super(arrows);
    }

    @Override
    protected void attack(Player target) {
        turn++;
        super.attack(target);
        if (turn % 3 == 0) {
            super.attack(target);
        }
    }
}
