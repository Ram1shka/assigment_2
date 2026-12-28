import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Playlist {
    private String name;
    private String creator;
    private List<MediaItem> items; // Data pool

    public Playlist(String name, String creator) {
        this.name = name;
        this.creator = creator;
        this.items = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public List<MediaItem> getItems() {
        return items;
    }

    public void addItem(MediaItem item) {
        items.add(item);
    }

    public MediaItem searchByTitle(String title) {
        for (MediaItem item : items) {
            if (item.getTitle().equalsIgnoreCase(title)) {
                return item;
            }
        }
        return null;
    }

    public List<MediaItem> filterByMinDuration(int minSeconds) {
        List<MediaItem> result = new ArrayList<>();
        for (MediaItem item : items) {
            if (item.getDurationSeconds() >= minSeconds) {
                result.add(item);
            }
        }
        return result;
    }

    public List<Song> filterSongsByGenre(String genre) {
        List<Song> result = new ArrayList<>();
        for (MediaItem item : items) {
            if (item instanceof Song) {
                Song song = (Song) item;
                if (song.getArtist().getGenre().equalsIgnoreCase(genre)) {
                    result.add(song);
                }
            }
        }
        return result;
    }

    public void sortByDuration() {
        items.sort(Comparator.comparingInt(MediaItem::getDurationSeconds));
    }

    public void sortByTitle() {
        items.sort(Comparator.comparing(MediaItem::getTitle));
    }

    public void showAll() {
        System.out.println("Playlist: \"" + name + "\" by " + creator + " (" + items.size() + " items)");
        for (MediaItem item : items) {
            System.out.println("  - " + item);
        }
    }

    @Override
    public String toString() {
        return "Playlist{name='" + name + "', creator='" + creator + "', itemsCount=" + items.size() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Playlist playlist = (Playlist) o;
        return Objects.equals(name, playlist.name)
                && Objects.equals(creator, playlist.creator)
                && Objects.equals(items, playlist.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, creator, items);
    }
}