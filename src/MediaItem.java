import java.util.Objects;

public abstract class MediaItem {
    private String title;
    private int durationSeconds;

    public MediaItem(String title, int durationSeconds) {
        this.title = title;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(int durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public abstract void play();
    public abstract String getMediaType();

    @Override
    public String toString() {
        return getMediaType() + ": \"" + title + "\" (" + durationSeconds + " sec)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MediaItem mediaItem = (MediaItem) o;
        return durationSeconds == mediaItem.durationSeconds && Objects.equals(title, mediaItem.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, durationSeconds);
    }
}
