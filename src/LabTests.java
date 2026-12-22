public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + description);
        } else {
            failed++;
            System.out.println("[FAIL] " + description);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Artist tests ===");
        Artist normalArtist = new Artist("Aru Nova", "pop", 2018);
        check("Artist keeps normal values", normalArtist.getName().equals("Aru Nova")
                && normalArtist.getGenre().equals("pop") && normalArtist.getDebutYear() == 2018);
        check("Artist is active from debut year", normalArtist.isActiveIn(2018));
        check("Artist is not active before debut year", !normalArtist.isActiveIn(2017));
        check("Boundary debut year 1900 is accepted", new Artist("Old", "jazz", 1900).getDebutYear() == 1900);
        check("Boundary debut year 2026 is accepted", new Artist("New", "pop", 2026).getDebutYear() == 2026);
        check("Invalid debut year becomes 0", new Artist("Unknown year", "pop", 1899).getDebutYear() == 0);
        check("Null and blank artist values use defaults", new Artist(null, "  ", 2027).toString()
                .equals("Unknown artist (other)"));

        System.out.println("\n=== Song tests ===");
        Song song = new Song("Midnight Road", normalArtist, 185);
        check("Song keeps normal values", song.getTitle().equals("Midnight Road")
                && song.getArtist() == normalArtist && song.getSeconds() == 185);
        check("Duration formats minutes and seconds", song.duration().equals("3:05"));
        check("A like is rejected before a play", !song.like() && song.getLikes() == 0);
        song.play();
        check("Play count increases", song.getPlays() == 1);
        check("One like is accepted after one play", song.like() && song.getLikes() == 1);
        check("Second like for the same play is rejected", !song.like() && song.getLikes() == 1);
        check("Like rate is calculated as a double", song.likeRate() == 1.0);
        check("Like rate is zero with no plays", new Song("Fresh", normalArtist, 60).likeRate() == 0.0);
        check("Boundary duration of 1 second", new Song("One second", normalArtist, 1).duration().equals("0:01"));
        check("Boundary duration of 3600 seconds", new Song("One hour", normalArtist, 3600).duration().equals("60:00"));
        Song invalidSong = new Song(" ", null, 3601);
        check("Invalid song values use unknown defaults", invalidSong.getTitle().equals("Untitled")
                && invalidSong.getArtist().getName().equals("Unknown artist")
                && invalidSong.getSeconds() == 0 && invalidSong.duration().equals("-:--"));

        System.out.println("\n=== Playlist tests ===");
        Playlist playlist = new Playlist("Test Playlist", 3);
        Song first = new Song("First", normalArtist, 60);
        Song second = new Song("Second", normalArtist, 120);
        Song third = new Song("Third", normalArtist, 180);
        check("Playlist accepts a song", playlist.add(first) && playlist.getCount() == 1);
        check("Playlist returns the song at a valid index", playlist.get(0) == first);
        check("Capacity below 1 is changed to 1", new Playlist("Small", 0).getCapacity() == 1);
        check("Capacity above 100 is changed to 100", new Playlist("Large", 101).getCapacity() == 100);
        check("Null song is rejected", !playlist.add(null));
        check("The same Song object cannot be added twice", !playlist.add(first));
        check("Invalid get index returns null", playlist.get(-1) == null && playlist.get(10) == null);
        check("Invalid remove index returns null", playlist.remove(5) == null);
        check("Invalid moveUp index returns false", !playlist.moveUp(0));

        playlist.add(second);
        playlist.add(third);
        check("Full playlist rejects another song", !playlist.add(new Song("Fourth", normalArtist, 30)));
        check("moveUp swaps a song with the previous one", playlist.moveUp(2) && playlist.get(1) == third);
        Song removed = playlist.remove(1);
        check("remove closes the gap and returns the song", removed == third && playlist.get(1) == second
                && playlist.getCount() == 2);
        check("remove clears the freed array cell", playlist.getSongs().length == playlist.getCount());

        Playlist tiePlaylist = new Playlist("Tie", 2);
        Song tieFirst = new Song("Tie first", normalArtist, 10);
        Song tieSecond = new Song("Tie second", normalArtist, 10);
        tiePlaylist.add(tieFirst);
        tiePlaylist.add(tieSecond);
        tieFirst.play();
        tieSecond.play();
        check("mostPlayed keeps the first song when plays are tied", tiePlaylist.mostPlayed() == tieFirst);
        check("mostPlayed returns null for an empty playlist", new Playlist("Empty", 2).mostPlayed() == null);

        Song[] songsCopy = tiePlaylist.getSongs();
        songsCopy[0] = null;
        check("getSongs returns a new array", songsCopy != tiePlaylist.getSongs());
        check("Changing the returned array does not change the playlist", tiePlaylist.get(0) == tieFirst);
        check("Playlist time is the sum of song lengths", tiePlaylist.totalSeconds() == 20);
        check("Blank playlist name uses its default", new Playlist("  ", 2).getName().equals("New playlist"));

        System.out.println("\n=== Test summary ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
