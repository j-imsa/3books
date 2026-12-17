package ch07.parent;

class Zombie {
    private int health = 20;

    void takeDamage(int amount) {
        health = Math.max(0, health - amount);
    }

    int getHealth() {
        return health;
    }
}

class ArmoredZombie extends Zombie {
    private int armor;

    ArmoredZombie(int armor) {
        this.armor = armor;
    }

    @Override
    void takeDamage(int amount) {
        int blocked = Math.min(armor, amount);
        armor = armor - blocked;
        super.takeDamage(amount - blocked);
    }
}

public class SuperDemo {
    public static void main(String[] args) {
        Zombie plain = new Zombie();
        Zombie armored = new ArmoredZombie(8);

        for (int hit = 1; hit <= 3; hit++) {
            plain.takeDamage(6);
            armored.takeDamage(6);
            System.out.println("Hit " + hit
                    + ": plain=" + plain.getHealth()
                    + " armored=" + armored.getHealth());
        }
    }
}
