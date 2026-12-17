package ch07.dispatch;

class Mob {
    String sound() {
        return "...";
    }
}

class Zombie extends Mob {
    @Override
    String sound() {
        return "Uuurgh!";
    }

    void breakDoor() {
        System.out.println("The door is gone.");
    }
}

class Skeleton extends Mob {
    @Override
    String sound() {
        return "Clack clack";
    }
}

public class DispatchDemo {
    public static void main(String[] args) {
        Mob[] mobs = {new Zombie(), new Skeleton(), new Mob()};

        for (Mob mob : mobs) {
            System.out.println(mob.sound());
        }

        for (Mob mob : mobs) {
            if (mob instanceof Zombie zombie) {
                zombie.breakDoor();
            }
        }
    }
}
