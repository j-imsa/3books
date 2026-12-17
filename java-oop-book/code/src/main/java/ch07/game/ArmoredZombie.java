package ch07.game;

public class ArmoredZombie extends Zombie {
    private int armor;

    public ArmoredZombie(int armor) {
        super("Armored zombie");
        this.armor = armor;
    }

    @Override
    public void takeDamage(int amount) {
        int blocked = Math.min(armor, amount);
        armor = armor - blocked;
        super.takeDamage(amount - blocked);
    }
}
