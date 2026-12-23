public class StreamPulseRunner {
    public static void main(String[] args) {
        PlaylistManager gymMix = new PlaylistManager("Morning Cardio", 10);

        gymMix.addSong(new Song("Blinding Lights", "The Weeknd", 200, false));
        gymMix.addSong(new Song("Bad Guy", "Billie Eilish", 194, true));
        gymMix.addSong(new Song("Levitating", "Dua Lipa", 203, false));
        gymMix.addSong(new Song("Starboy", "The Weeknd", 230, true));
        gymMix.addSong(new Song("Espresso", "Sabrina Carpenter", 175, false));

        System.out.println("=== TEST 1: Formatted Duration ===");
        System.out.println("Expected: \"Espresso\" by Sabrina Carpenter (2:55) - Plays: 0");
        System.out.println("Actual:   " + gymMix.getArtistSpotlight("Sabrina Carpenter")); // Also tests extension later
        //Song[] spotlight = gymMix.getArtistSpotlight("Sabrina Carpenter");
        //System.out.println("Actual:   " + spotlight[0]); 

        System.out.println("\n=== TEST 2: Play Song (Case-Insensitive) ===");
        boolean played = gymMix.playSong("levitating");
        gymMix.playSong("LEVITATING");
        System.out.println("Expected played = true | Actual = " + played);

        System.out.println("\n=== TEST 3: Clean & Short Songs (<= 200 sec) ===");
        // Only "Blinding Lights" (200s, clean) and "Espresso" (175s, clean) qualify -> Expected: 2
        System.out.println("Expected: 2 | Actual: " + gymMix.countCleanShortSongs(200));

        System.out.println("\n=== TEST 4: Most Played Song ===");
        System.out.println("Expected: Levitating (2 plays) | Actual: " + gymMix.getMostPlayedSong());

        System.out.println("\n=== TEST 5: Duplicate Check ===");
        System.out.println("Expected: false | Actual: " + gymMix.hasDuplicateTitles());

        System.out.println("\n=== TEST 6: Edge Case - Empty Title Initials ===");
        PlaylistManager edgeTest = new PlaylistManager("Edge Cases", 2);
        edgeTest.addSong(new Song("   ", "Unknown", 120, false));
        edgeTest.addSong(new Song("valid", "Artist", 120, false));
        System.out.println("Expected initials: V | Actual: " + edgeTest.getTitleInitials());
        System.out.println("Expected most played: valid | Actual: " + edgeTest.getMostPlayedSong());
    }
}