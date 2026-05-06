package org.example;

import org.example.Entities.Playlist;
import org.example.Entities.Song;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class PlaylistGenerator {
    public static List<Playlist> generate() {
        final int NUM_PLAYLISTS = 3;
        final int SONGS_PER_PLAYLIST = 4;
        final double MAX_DURATION = 3.0;

        ThreadLocalRandom rand = ThreadLocalRandom.current();
        List<Song> songPool = new ArrayList<>();

        // 1. Generate enough songs to fill playlists (12 unique tracks)
        System.out.println("⏳ Generating songs with duration <= " + MAX_DURATION + "...");
        for (int i = 1; i <= NUM_PLAYLISTS * SONGS_PER_PLAYLIST; i++) {
            double raw = rand.nextDouble(0.5, MAX_DURATION + 0.01);
            double duration = Math.round(raw * 100.0) / 100.0;
            duration = Math.min(duration, MAX_DURATION); // Strict safety cap
            songPool.add(new Song("Track_" + i, 3));
        }

        // 2. Create exactly 3 playlists, each with exactly 4 songs
        System.out.println("\n⏳ Assigning songs to playlists...\n");
        List<Playlist> playlists = new ArrayList<>(NUM_PLAYLISTS);

        // Shuffle once to randomize assignment
        Collections.shuffle(songPool, rand);
        int songIndex = 0;

        for (int i = 1; i <= NUM_PLAYLISTS; i++) {
            Playlist pl = new Playlist("Playlist_" + i);
            System.out.println("--- Populating " + pl.getName() + " ---");

            for (int j = 0; j < SONGS_PER_PLAYLIST; j++) {
                pl.addSong(songPool.get(songIndex++));
            }
            playlists.add(pl);
        }

        // 3. Verification Output
        System.out.println("\n✅ GENERATION COMPLETE");
        System.out.println("Total Playlists: " + playlists.size());
        for (Playlist pl : playlists) {
            System.out.printf("\n📋 %s (%d songs)%n", pl.getName(), pl.getSongs().size());
            double maxInPL = 0;
            for (Song s : pl.getSongs()) {
                System.out.printf("   • %s | %.2f mins%n", s.getSongName(), s.getDuration());
                maxInPL = Math.max(maxInPL, s.getDuration());
            }
            System.out.printf("   🎵 Max duration in playlist: %.2f mins%n", maxInPL);
        }

        return playlists;
    }
}