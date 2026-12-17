package ch07.firststep;

class Mob {
    private int health;

    Mob(int health) {
        this.health = health;
    }

    void takeDamage(int amount) {
        health = Math.max(0, health - amount);
    }

    int getHealth() {
        return health;
    }
}

class Zombie extends Mob {
    Zombie() {
        super(20);
    }
}

class Skeleton extends Mob {
    private int arrows = 3;

    Skeleton() {
        super(15);
    }

    int getArrows() {
        return arrows;
    }
}

public class FirstInheritance {
    public static void main(String[] args) {
        Zombie zombie = new Zombie();
        Skeleton skeleton = new Skeleton();

        zombie.takeDamage(50);
        skeleton.takeDamage(50);

        System.out.println("Zombie health:   " + zombie.getHealth());
        System.out.println("Skeleton health: " + skeleton.getHealth());
        System.out.println("Skeleton arrows: " + skeleton.getArrows());
    }
}
