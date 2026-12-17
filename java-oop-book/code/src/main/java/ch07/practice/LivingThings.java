package ch07.practice;

abstract class LivingEntity {
    private final String name;
    private int health;

    protected LivingEntity(String name, int health) {
        this.name = name;
        this.health = health;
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
}

class Player extends LivingEntity {
    Player(String name, int health) {
        super(name, health);
    }
}

abstract class Mob extends LivingEntity {
    private final int power;

    protected Mob(String name, int health, int power) {
        super(name, health);
        this.power = power;
    }

    protected abstract String sound();

    protected void attack(LivingEntity target) {
        target.takeDamage(power);
    }
}

class Zombie extends Mob {
    Zombie() {
        super("Zombie", 20, 3);
    }

    @Override
    protected String sound() {
        return "Uuurgh!";
    }
}

public class LivingThings {
    public static void main(String[] args) {
        LivingEntity[] everyone = {new Player("Sara", 20), new Zombie()};
        Zombie angry = new Zombie();

        for (LivingEntity one : everyone) {
            angry.attack(one);
            System.out.println(one.getName() + ": " + one.getHealth());
        }
    }
}
