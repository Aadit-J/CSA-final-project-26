public class Song {
    private String title;
    private String artist;
    private int durationSeconds;
    private boolean isExplicit;
    private int playCount;

    public Song(String title, String artist, int durationSeconds, boolean isExplicit) {
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
        this.isExplicit = isExplicit;
        this.playCount = 0;
    }

    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public int getDurationSeconds() { return durationSeconds; }
    public boolean isExplicit() { return isExplicit; }
    public int getPlayCount() { return playCount; }

    public void incrementPlays() {
        playCount++;
    }

    /**
     * Returns formatted duration as "M:SS" (e.g., 185 seconds -> "3:05").
     *
     * BUG 1
     * Symptom: 175 seconds printed "58" instead of "2:55".
     * Root Cause: mins + secs + "" adds the two ints together numerically
     *             (2 + 55 = 57) before the empty String is ever concatenated,
     *             and there is no ":" separator or zero-padding.
     * Fix: Build the String explicitly: minutes, a ":", and seconds padded
     *      with a leading "0" when secs < 10 (so 185 -> "3:05", 180 -> "3:00").
     *
     * @author Aadit
     * @reviewer Arhaan
     */
    public String getFormattedDuration() {
        int mins = durationSeconds / 60;
        int secs = durationSeconds % 60;

        if (secs < 10) {
            return mins + ":0" + secs;
        }
        return mins + ":" + secs;
    }

    public String toString() {
        return "\"" + title + "\" by " + artist + " (" + getFormattedDuration() + ") - Plays: " + playCount;
    }
}
