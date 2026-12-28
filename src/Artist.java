import java.util.Objects;

public class Artist {
    private String name;
    private String genre;
    private int monthlyListeners;

    public Artist(String name, String genre, int monthlyListeners) {
        this.name = name;
        this.genre = genre;
        this.monthlyListeners = monthlyListeners;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getMonthlyListeners() {
        return monthlyListeners;
    }

    public void setMonthlyListeners(int monthlyListeners) {
        this.monthlyListeners = monthlyListeners;
    }

    @Override
    public String toString() {
        return name + " [" + genre + ", listeners: " + monthlyListeners + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Artist artist = (Artist) o;
        return monthlyListeners == artist.monthlyListeners
                && Objects.equals(name, artist.name)
                && Objects.equals(genre, artist.genre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, genre, monthlyListeners);
    }
}