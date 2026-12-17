package patterns;

abstract class Level {
    public final void play() {
        System.out.println("== " + name() + " ==");
        build();
        System.out.println("Player enters");
        if (hasBoss()) {
            System.out.println("Boss appears");
        }
        System.out.println("Level finished");
    }

    protected abstract String name();

    protected abstract void build();

    protected boolean hasBoss() {
        return false;
    }
}

class Forest extends Level {
    @Override
    protected String name() {
        return "Forest";
    }

    @Override
    protected void build() {
        System.out.println("Planting trees");
    }
}

class Castle extends Level {
    @Override
    protected String name() {
        return "Castle";
    }

    @Override
    protected void build() {
        System.out.println("Raising walls");
    }

    @Override
    protected boolean hasBoss() {
        return true;
    }
}

public class TemplateMethodDemo {
    public static void main(String[] args) {
        Level[] levels = {new Forest(), new Castle()};
        for (Level level : levels) {
            level.play();
        }
    }
}
