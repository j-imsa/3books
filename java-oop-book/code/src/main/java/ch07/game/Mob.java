package ch07.game;

public abstract class Mob {
    private final String name;
    private final int power;
    private int health;

    protected Mob(String name, int health, int power) {
        this.name = name;
        this.health = health;
        this.power = power;
    }

    public final void takeTurn(Player target) {
        if (!isAlive()) {
            return;
        }
        System.out.println(name + ": " + sound());
        attack(target);
    }

    protected abstract String sound();

    protected void attack(Player target) {
        target.takeDamage(power);
    }

    public void takeDamage(int amount) {
        health = Math.max(0, health - amount);
    }

    public boolean isAlive() {
        return health > 0;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getPower() {
        return power;
    }

    @Override
    public String toString() {
        return name + " (" + health + " hp)";
    }
}
