package org.example.Entities;

import org.example.Enums.SONGSTATE;
import org.example.Managers.DeviceManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Playlist {
    private String id;
    private String name;
    private List<Song> next;
    private List<Song> history;
    private Song currentSong;
    private double currentDuration;
    private SONGSTATE currentState;
    private DeviceManager manager;
    private boolean isPaused;
    public Playlist(String name, DeviceManager deviceManager)
    {
        this.id = String.format("%s_playlist",name);
        this.name = name;
        next = new ArrayList<>();
        history = new ArrayList<>();
        currentDuration = 0.0;
        currentState = SONGSTATE.NONE;
        this.manager = deviceManager;
        this.isPaused = false;
    }
    private boolean isPresent(Song song)
    {
        return (next.stream().anyMatch(song1 -> Objects.equals(song1.getName(),song.getName()))
        || history.stream().anyMatch(song1 -> Objects.equals(song1.getName(),song.getName())));
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Song> getNext() {
        return next;
    }

    public List<Song> getHistory() {
        return history;
    }

    public Song getCurrentSong() {
        return currentSong;
    }

    public double getCurrentDuration() {
        return currentDuration;
    }

    public SONGSTATE getCurrentState() {
        return currentState;
    }

    public void playCurrentSong() {
        if (currentSong == null) {
            System.out.println("No song selected.");
            return;
        }

        System.out.println("Playing: " + currentSong.getName() + " by " + currentSong.getArtist());
        this.manager.playSong(currentSong);
        this.currentState = SONGSTATE.PLAY;

        double duration = currentDuration;
        long totalMillis = (long)(duration * 1000);
        long start = System.currentTimeMillis();

        try {
            while (true) {
                long elapsed = System.currentTimeMillis() - start;
                this.currentDuration = elapsed;

                if (elapsed >= totalMillis) {
                    System.out.println("Finished: " + currentSong.getName());
                    this.currentState = SONGSTATE.NONE;
                    this.next.remove(currentSong);
                    this.history.add(currentSong);
                    break;
                }

                if(isPaused)
                {
                    this.currentState = SONGSTATE.PAUSE;
                    break;
                }
                // Log every 3 seconds
                if (elapsed > 0 && elapsed % 3000 < 100) {
                    System.out.println("Elapsed: " + (elapsed / 1000.0) + "s");
                    System.out.println("Continuing song: " + this.currentSong.getName());
                }

                Thread.sleep(100); // small sleep chunk
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Playback interrupted.");
        }
    }
    public void addSong(Song song)
    {
        if(isPresent(song))
        {
            System.out.println(String.format("%s is already present in the playlist",song.getName()));
            return;
        }
        next.add(song);
        System.out.println(String.format("%s added to the playlist",song.getName()));
    }
    public void removeSong(Song song)
    {
        if(!isPresent(song))
        {
            System.out.println(String.format("%s is not present in the playlist",song.getName()));
            return;
        }
        next.remove(song);
        history.remove(song);
        System.out.println(String.format("%s removed from the playlist",song.getName()));
    }
    public void play(Song song)
    {
        if(!isPresent(song))
        {
            System.out.println(String.format("%s is not present in the playlist",song.getName()));
            return;
        }
        if(this.currentSong!=null)
        {
            next.remove(this.currentSong);
            history.remove(this.currentSong);
            history.add(this.currentSong);
        }
        this.currentSong = song;
        this.currentDuration = song.getDuration();
        playCurrentSong();
    }
    public void resume()
    {
        this.isPaused = false;
        playCurrentSong();
    }
    public void pause()
    {
        this.isPaused = true;
    }
}
