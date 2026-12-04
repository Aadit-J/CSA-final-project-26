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
     *
     * BUG 2 (loop bound)
     * Symptom: NullPointerException when playing a title that is not found
     *          (or found late) because the loop reaches empty slots.
     * Root Cause: The loop ran to songs.length (capacity = 10), but only the
     *             first songCount slots hold Songs; the rest are null, so
     *             songs[i].getTitle() is called on null.
     * Fix: Loop only while i < songCount.
     *
     * BUG 3 (case-insensitive comparison)
     * Symptom: playSong("levitating") returned false and no play was counted.
     * Root Cause: (a) Strings are immutable, so currentTitle.toLowerCase() and
     *             targetTitle.toLowerCase() return new Strings that were thrown
     *             away; (b) == compares object references (memory addresses),
     *             not the characters inside the Strings.
     * Fix: Use equalsIgnoreCase(), which compares contents and ignores case.
     *
     * @author Aadit
     * @reviewer Arhaan
     */
    public boolean playSong(String targetTitle) {
        for (int i = 0; i < songCount; i++) {
            String currentTitle = songs[i].getTitle();
            if (currentTitle.equalsIgnoreCase(targetTitle)) {
                songs[i].incrementPlays();
                return true;
            }
        }
        return false;
    }

    /**
     * Counts how many songs are clean (NOT explicit) AND shorter than or equal to maxSeconds.
     *
     * BUG 4
     * Symptom: Returned 4 instead of 2 on the sample playlist (it counted
     *          explicit songs that were short, and long songs that were clean).
     * Root Cause: Boolean logic used || (OR), so a song counted if EITHER
     *             condition was true, instead of BOTH.
     * Fix: Use && so a song counts only when it is clean AND within maxSeconds.
     *
     * @author Aadit
     * @reviewer Arhaan
     */
    public int countCleanShortSongs(int maxSeconds) {
        int count = 0;
        for (int i = 0; i < songCount; i++) {
            if (!songs[i].isExplicit() && songs[i].getDurationSeconds() <= maxSeconds) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the Song with the highest play count. Returns null if playlist is empty.
     *
     * BUG 5
     * Symptom: ArrayIndexOutOfBounds / NullPointerException whenever this
     *          method is called on a non-empty playlist.
     * Root Cause: The loop condition i <= songCount goes one index too far.
     *             Valid indices are 0..songCount-1, so songs[songCount] is
     *             either null or past the end of the array.
     * Fix: Use i < songCount.
     *
     * @author Arhaan
     * @reviewer Aadit
     */
    public Song getMostPlayedSong() {
        if (songCount == 0) {
            return null;
        }
        Song topSong = songs[0];
        for (int i = 1; i < songCount; i++) {
            if (songs[i].getPlayCount() > topSong.getPlayCount()) {
                topSong = songs[i];
            }
        }
        return topSong;
    }

    /**
     * Generates a single String containing the initials of every song title in the playlist.
     * Example: "Blinding Lights" and "Levitating" -> "BL"
     *
     * BUG 6
     * Symptom: StringIndexOutOfBoundsException when a title is empty or only
     *          whitespace (e.g., "   ").
     * Root Cause: trim() turns "   " into "", and "".substring(0, 1) asks for
     *             a character that does not exist.
     * Fix: After trimming, skip any title whose length is 0 so it contributes
     *      no initial.
     *
     * @author Arhaan
     * @reviewer Aadit
     */
    public String getTitleInitials() {
        String initials = "";
        for (int i = 0; i < songCount; i++) {
            String t = songs[i].getTitle().trim();
            if (t.length() > 0) {
                initials += t.substring(0, 1).toUpperCase();
            }
        }
        return initials;
    }

    /**
     * Checks if the playlist contains duplicate song titles (case-insensitive).
     *
     * BUG 7
     * Symptom: Always returned true, even when every title was unique.
     * Root Cause: The inner loop started at j = 0, so every song was compared
     *             with itself (i == j) and trivially matched.
     * Fix: Start the inner loop at j = i + 1 so each pair is compared once and
     *      a song is never compared with itself.
     *
     * @author Arhaan
     * @reviewer Aadit
     */
    public boolean hasDuplicateTitles() {
        for (int i = 0; i < songCount; i++) {
            for (int j = i + 1; j < songCount; j++) {
                if (songs[i].getTitle().equalsIgnoreCase(songs[j].getTitle())) {
                    return true;
                }
            }
        }
        return false;
    }

    // =========================================================================
    // STUDENT EXTENSION METHODS
    // =========================================================================
        public String getPlaylistName() {
    return playlistName;
    }
    /**
     * Removes the first song matching title (case-insensitive), shifts remaining
     * elements left, sets the vacated trailing slot to null, and updates songCount.
     *
     * @author Aadit
     * @reviewer Arhaan
     */
    public boolean removeSong(String title) {
        // Find the index of the first match (only search filled slots)
        int index = -1;
        for (int i = 0; i < songCount; i++) {
            if (songs[i].getTitle().equalsIgnoreCase(title)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            return false;
        }

        // Shift everything after the removed song one slot to the left
        for (int i = index; i < songCount - 1; i++) {
            songs[i] = songs[i + 1];
        }

        // Clear the duplicate left in the last used slot, then shrink the count
        songs[songCount - 1] = null;
        songCount--;
        return true;
    }

    /**
     * Returns a new, exact-sized Song[] containing all songs by the given artist (case-insensitive).
     *
     * @author Arhaan
     * @reviewer Aadit
     */
    public Song[] getArtistSpotlight(String artist) {
        // Pass 1: count matches so the new array is exactly the right size
        int matches = 0;
        for (int i = 0; i < songCount; i++) {
            if (songs[i].getArtist().equalsIgnoreCase(artist)) {
                matches++;
            }
        }

        // Pass 2: copy matches into the new array (length 0 if none)
        Song[] result = new Song[matches];
        int next = 0;
        for (int i = 0; i < songCount; i++) {
            if (songs[i].getArtist().equalsIgnoreCase(artist)) {
                result[next] = songs[i];
                next++;
            }
        }
        return result;
    }
}