package ch07.game;

public class Bomber extends Mob {
    private int fuse = 3;

    public Bomber() {
        super("Bomber", 10, 12);
    }

    @Override
    protected String sound() {
        return fuse > 1 ? "Tssss..." : "BOOM!";
    }

    @Override
    protected void attack(Player target) {
        fuse--;
        if (fuse == 0) {
            super.attack(target);
            takeDamage(getHealth());
        }
    }
}
