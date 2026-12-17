package ch07.game;

public class FirstNight {
    public static void main(String[] args) {
        Player player = new Player("Sara", 40);
        Mob[] mobs = {new Zombie(), new Skeleton(2), new Bomber(), new ArmoredZombie(8)};

        for (int turn = 1; turn <= 4 && player.isAlive(); turn++) {
            System.out.println("--- Turn " + turn + " ---");
            for (Mob mob : mobs) {
                mob.takeTurn(player);
                mob.takeDamage(5);
            }
            System.out.println(player.getName() + ": " + player.getHealth() + " hp");
        }

        System.out.println("--- Morning ---");
        for (Mob mob : mobs) {
            System.out.println(mob);
        }
    }
}
