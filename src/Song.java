import java.util.Objects;

public class Song extends MediaItem {
    private Artist artist;

    public Song(String title, Artist artist, int durationSeconds) {
        super(title, durationSeconds);
        this.artist = artist;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    @Override
    public void play() {
        System.out.println("Playing song: \"" + getTitle() + "\" by " + artist.getName());
    }

    @Override
    public String getMediaType() {
        return "Song";
    }

    @Override
    public String toString() {
        return "Song: \"" + getTitle() + "\" | Artist: " + artist.getName()
                + " | Genre: " + artist.getGenre() + " | Duration: " + getDurationSeconds() + " sec";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Song song = (Song) o;
        return Objects.equals(artist, song.artist);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), artist);
    }
}