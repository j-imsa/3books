package uml;

import java.util.ArrayList;

public class Playlist {
    private final String name;
    private final ArrayList<Song> songs = new ArrayList<>();

    public Playlist(String name) {
        this.name = name;
    }

    public void add(Song song) {
        songs.add(song);
    }

    public int totalSeconds() {
        int total = 0;
        for (Song song : songs) {
            total += song.getSeconds();
        }
        return total;
    }

    public void printTo(Printer printer) {
        printer.print(name + ": " + songs.size() + " songs");
    }
}
