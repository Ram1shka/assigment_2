import java.util.List;

public class Main {
    public static void main(String[] args) {
        Artist weeknd = new Artist("The Weeknd", "Synth-pop", 110000000);
        Artist queen = new Artist("Queen", "Rock", 52000000);
        Artist daftPunk = new Artist("Daft Punk", "Electronic", 25000000);

        Song s1 = new Song("Blinding Lights", weeknd, 200);
        Song s2 = new Song("Bohemian Rhapsody", queen, 354);
        Song s3 = new Song("Save Your Tears", weeknd, 215);
        Song s4 = new Song("Instant Crush", daftPunk, 337);
        Podcast p1 = new Podcast("Java OOP Deep Dive", "Alex", 1200);

        Playlist playlist = new Playlist("My Favorites", "Alram");
        playlist.addItem(s1);
        playlist.addItem(s2);
        playlist.addItem(s3);
        playlist.addItem(s4);
        playlist.addItem(p1);

        System.out.println("=== All Items in Playlist ===");
        playlist.showAll();

        System.out.println("\n=== Polymorphism: play() ===");
        for (MediaItem item : playlist.getItems()) {
            item.play();
        }

        System.out.println("\n=== Search by title: \"Blinding Lights\" ===");
        MediaItem found = playlist.searchByTitle("Blinding Lights");
        System.out.println(found != null ? "Found: " + found : "Not found");

        System.out.println("\n=== Filter: duration >= 300 sec ===");
        List<MediaItem> longItems = playlist.filterByMinDuration(300);
        for (MediaItem item : longItems) {
            System.out.println(item);
        }

        System.out.println("\n=== Filter songs by genre: Synth-pop ===");
        List<Song> popSongs = playlist.filterSongsByGenre("Synth-pop");
        for (Song song : popSongs) {
            System.out.println(song);
        }

        System.out.println("\n=== Sorted by duration (ascending) ===");
        playlist.sortByDuration();
        playlist.showAll();

        System.out.println("\n=== equals() and hashCode() check ===");
        Song s1Copy = new Song("Blinding Lights", new Artist("The Weeknd", "Synth-pop", 110000000), 200);
        System.out.println("s1 equals s1Copy: " + s1.equals(s1Copy));
        System.out.println("s1 hashCode: " + s1.hashCode());
        System.out.println("s1Copy hashCode: " + s1Copy.hashCode());
        System.out.println("s1 equals s2: " + s1.equals(s2));
    }
}