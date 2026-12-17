package ch07.game;

public class Skeleton extends Mob {
    private int arrows;

    public Skeleton(int arrows) {
        super("Skeleton", 15, 4);
        this.arrows = arrows;
    }

    @Override
    protected String sound() {
        return arrows > 0 ? "Twang!" : "Clack clack";
    }

    @Override
    protected void attack(Player target) {
        if (arrows > 0) {
            arrows--;
            super.attack(target);
        }
    }
}
