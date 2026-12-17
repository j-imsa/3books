package ch07.copypaste;

class Zombie {
    private int health = 20;

    void takeDamage(int amount) {
        health = Math.max(0, health - amount);
    }

    int getHealth() {
        return health;
    }
}

class Skeleton {
    private int health = 15;

    void takeDamage(int amount) {
        health = health - amount;
    }

    int getHealth() {
        return health;
    }
}

public class CopyPasteDemo {
    public static void main(String[] args) {
        Zombie zombie = new Zombie();
        Skeleton skeleton = new Skeleton();

        zombie.takeDamage(50);
        skeleton.takeDamage(50);

        System.out.println("Zombie health:   " + zombie.getHealth());
        System.out.println("Skeleton health: " + skeleton.getHealth());
    }
}
