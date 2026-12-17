package uml;

public class Podcast extends Media {
    private final int episode;

    public Podcast(String title, int seconds, int episode) {
        super(title, seconds);
        this.episode = episode;
    }

    @Override
    public String label() {
        return getTitle() + " #" + episode;
    }
}
