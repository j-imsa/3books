package ch07.dispatch;

class Base {
    String label = "base field";

    static String kind() {
        return "base static";
    }

    String describe() {
        return "base method";
    }
}

class Derived extends Base {
    String label = "derived field";

    static String kind() {
        return "derived static";
    }

    @Override
    String describe() {
        return "derived method";
    }
}

public class HidingDemo {
    public static void main(String[] args) {
        Base thing = new Derived();

        System.out.println(thing.describe());
        System.out.println(thing.label);
        System.out.println(thing.kind());
    }
}
