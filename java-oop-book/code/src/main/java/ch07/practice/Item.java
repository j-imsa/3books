package ch07.practice;

import java.util.Objects;

public final class Item {
    private final String name;
    private final int level;

    public Item(String name, int level) {
        this.name = Objects.requireNonNull(name);
        this.level = level;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other instanceof Item that && level == that.level && name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, level);
    }

    @Override
    public String toString() {
        return name + " (level " + level + ")";
    }
}
