package ch07.parent;

class Greeter {
    Greeter() {
        System.out.println("Hello, " + name());
    }

    String name() {
        return "nobody";
    }
}

class LateGreeter extends Greeter {
    private final String name;

    LateGreeter(String name) {
        super();
        this.name = name;
    }

    @Override
    String name() {
        return name;
    }
}

class EarlyGreeter extends Greeter {
    private final String name;

    EarlyGreeter(String name) {
        this.name = name;
        super();
    }

    @Override
    String name() {
        return name;
    }
}

public class ConstructorTrap {
    public static void main(String[] args) {
        new LateGreeter("Sara");
        new EarlyGreeter("Sara");
    }
}
