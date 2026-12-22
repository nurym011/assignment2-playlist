public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        this.name = (name == null || name.isBlank()) ? "New playlist" : name.trim();

        int safeCapacity = capacity;
        if (safeCapacity < 1) {
            safeCapacity = 1;
        } else if (safeCapacity > 100) {
            safeCapacity = 100;
        }

        this.songs = new Song[safeCapacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return songs.length;
    }

    public boolean add(Song song) {
        if (song == null || count >= songs.length) {
            return false;
        }

        for (int i = 0; i < count; i++) {
            if (songs[i] == song) {
                return false;
            }
        }

        songs[count] = song;
        count++;
        return true;
    }

    public Song get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return songs[index];
    }

    public Song remove(int index) {
        if (index < 0 || index >= count) {
            return null;
        }

        Song removedSong = songs[index];
        for (int i = index; i < count - 1; i++) {
            songs[i] = songs[i + 1];
        }

        count--;
        songs[count] = null;
        return removedSong;
    }

    public boolean moveUp(int index) {
        if (index < 1 || index >= count) {
            return false;
        }

        Song previousSong = songs[index - 1];
        songs[index - 1] = songs[index];
        songs[index] = previousSong;
        return true;
    }

    public void playAll() {
        for (int i = 0; i < count; i++) {
            songs[i].play();
        }
    }

    public int totalSeconds() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += songs[i].getSeconds();
        }
        return total;
    }

    public Song mostPlayed() {
        if (count == 0) {
            return null;
        }

        Song mostPlayedSong = songs[0];
        for (int i = 1; i < count; i++) {
            if (songs[i].getPlays() > mostPlayedSong.getPlays()) {
                mostPlayedSong = songs[i];
            }
        }
        return mostPlayedSong;
    }

    public Song[] getSongs() {
        Song[] copy = new Song[count];
        System.arraycopy(songs, 0, copy, 0, count);
        return copy;
    }

    @Override
    public String toString() {
        int total = totalSeconds();
        int minutes = total / 60;
        int seconds = total % 60;
        return name + " | Songs: " + count + "/" + songs.length
                + " | Total time: " + String.format("%d:%02d", minutes, seconds);
    }

    public void printReport() {
        System.out.println(toString());
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + songs[i]);
        }
    }
}
