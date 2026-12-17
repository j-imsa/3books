package ch07.practice;

import ch07.game.Skeleton;

public class ShieldedSkeleton extends Skeleton {
    private int shield;

    public ShieldedSkeleton(int arrows, int shield) {
        super(arrows);
        this.shield = shield;
    }

    @Override
    public void takeDamage(int amount) {
        if (shield > 0) {
            shield--;
        } else {
            super.takeDamage(amount);
        }
    }
}
