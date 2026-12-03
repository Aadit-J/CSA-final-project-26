public class PlaylistManager {
    private String playlistName;
    private Song[] songs;
    private int songCount;

    public PlaylistManager(String playlistName, int capacity) {
        this.playlistName = playlistName;
        this.songs = new Song[capacity];
        this.songCount = 0;
    }

    public int getSongCount() {
        return songCount;
    }

    /**
     * Adds a song if there is capacity remaining.
     */
    public boolean addSong(Song s) {
        if (s == null || songCount >= songs.length) {
            return false;
        }
        songs[songCount] = s;
        songCount++;
        return true;
    }

    /**
     * Plays a song matching the given title (case-insensitive) and increments its play count.
     * Returns true if found and played, false otherwise.
     */
    public boolean playSong(String targetTitle) {
        for (int i = 0; i < songs.length; i++) {
            String currentTitle = songs[i].getTitle();
            currentTitle.toLowerCase();
            targetTitle.toLowerCase();
            if (currentTitle == targetTitle) {
                songs[i].incrementPlays();
                return true;
            }
        }
        return false;
    }

    /**
     * Counts how many songs are clean (NOT explicit) AND shorter than or equal to maxSeconds.
     */
    public int countCleanShortSongs(int maxSeconds) {
        int count = 0;
        for (int i = 0; i < songCount; i++) {
            if (!songs[i].isExplicit() || songs[i].getDurationSeconds() <= maxSeconds) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the Song with the highest play count. Returns null if playlist is empty.
     */
    public Song getMostPlayedSong() {
        if (songCount == 0) {
            return null;
        }
        Song topSong = songs[0];
        for (int i = 1; i <= songCount; i++) {
            if (songs[i].getPlayCount() > topSong.getPlayCount()) {
                topSong = songs[i];
            }
        }
        return topSong;
    }

    /**
     * Generates a single String containing the initials of every song title in the playlist.
     * Example: "Blinding Lights" and "Levitating" -> "BL"
     */
    public String getTitleInitials() {
        String initials = "";
        for (int i = 0; i < songCount; i++) {
            String t = songs[i].getTitle().trim();
            initials += t.substring(0, 1).toUpperCase();
        }
        return initials;
    }

    /**
     * Checks if the playlist contains duplicate song titles (case-insensitive).
     */
    public boolean hasDuplicateTitles() {
        for (int i = 0; i < songCount; i++) {
            for (int j = 0; j < songCount; j++) {
                if (songs[i].getTitle().equalsIgnoreCase(songs[j].getTitle())) {
                    return true;
                }
            }
        }
        return false;
    }

    // =========================================================================
    // TODO: STUDENT EXTENSION METHODS (Write from scratch below)
    // =========================================================================

    /**
     * Removes the first song matching title (case-insensitive), shifts remaining
     * elements left, sets the vacated trailing slot to null, and updates songCount.
     */
    public boolean removeSong(String title) {
        // TODO: Implement this method
        return false;
    }

    /**
     * Returns a new, exact-sized Song[] containing all songs by the given artist (case-insensitive).
     */
    public Song[] getArtistSpotlight(String artist) {
        // TODO: Implement this method
        return new Song[0];
    }
}