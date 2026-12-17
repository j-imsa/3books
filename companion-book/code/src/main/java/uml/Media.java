package uml;

public abstract class Media {
    private final String title;
    private final int seconds;

    protected Media(String title, int seconds) {
        this.title = title;
        this.seconds = seconds;
    }

    public String getTitle() {
        return title;
    }

    public int getSeconds() {
        return seconds;
    }

    public abstract String label();
}
