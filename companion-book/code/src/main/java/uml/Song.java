package uml;

public class Song extends Media {
    private final String singer;

    public Song(String title, int seconds, String singer) {
        super(title, seconds);
        this.singer = singer;
    }

    @Override
    public String label() {
        return getTitle() + " - " + singer;
    }
}
