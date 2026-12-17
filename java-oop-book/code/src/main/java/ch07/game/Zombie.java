package ch07.game;

public class Zombie extends Mob {
    public Zombie() {
        this("Zombie");
    }

    protected Zombie(String name) {
        super(name, 20, 3);
    }

    @Override
    protected String sound() {
        return "Uuurgh!";
    }
}
