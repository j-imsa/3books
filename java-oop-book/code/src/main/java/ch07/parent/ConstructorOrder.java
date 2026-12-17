package ch07.parent;

class Entity {
    Entity() {
        System.out.println("1. Entity is ready");
    }
}

class Monster extends Entity {
    Monster() {
        System.out.println("2. Monster is ready");
    }
}

class Boss extends Monster {
    Boss() {
        System.out.println("3. Boss is ready");
    }
}

public class ConstructorOrder {
    public static void main(String[] args) {
        new Boss();
    }
}
