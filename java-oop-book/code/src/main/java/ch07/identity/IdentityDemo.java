package ch07.identity;

import java.util.ArrayList;

class RawPosition {
    private final int x;
    private final int y;

    RawPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

public class IdentityDemo {
    public static void main(String[] args) {
        RawPosition raw = new RawPosition(3, 7);
        System.out.println(raw.equals(new RawPosition(3, 7)));

        BlockPosition chest = new BlockPosition(3, 7);
        System.out.println(chest.equals(new BlockPosition(3, 7)));
        System.out.println(chest);

        ArrayList<BlockPosition> opened = new ArrayList<>();
        opened.add(chest);
        System.out.println(opened.contains(new BlockPosition(3, 7)));
    }
}
