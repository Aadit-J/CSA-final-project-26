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
     */
    public String getFormattedDuration() {
        int mins = durationSeconds / 60;
        int secs = durationSeconds % 60;
       
	return mins + secs + ""; 
    }

    public String toString() {
        return "\"" + title + "\" by " + artist + " (" + getFormattedDuration() + ") - Plays: " + playCount;
    }
}