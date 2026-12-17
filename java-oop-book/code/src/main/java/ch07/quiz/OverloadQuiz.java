package ch07.quiz;

class Mob {
    void meet(Mob other) {
        System.out.println("mob meets mob");
    }
}

class Zombie extends Mob {
    void meet(Zombie other) {
        System.out.println("zombie meets zombie");
    }
}

public class OverloadQuiz {
    public static void main(String[] args) {
        Mob first = new Zombie();
        Zombie second = new Zombie();

        first.meet(second);
        second.meet(second);
        second.meet(first);
    }
}
