package org.example.Entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Playlist {
    private String name;
    private List<Song> songs;
    private List<Song> history;
    private Song currentSong;
    private double currentDuration;
    private volatile boolean isPaused;
    public Playlist(String name)
    {
        this.name = name;
        songs = new ArrayList<>();
        history = new ArrayList<>();
        isPaused = false;
    }
    public String getName() {
        return name;
    }
    public List<Song> getSongs() {
        return songs;
    }

    @Override
    public boolean equals(Object o)
    {
        if(this == o)
        {
            return true;
        }

        if(o == null || getClass()!=o.getClass())
            return false;

        Playlist playlist = (Playlist) o;
        return Objects.equals(playlist.getName(), name);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(name);
    }

    public boolean isPaused() {
        return isPaused;
    }

    public void setPaused(boolean paused) {
        isPaused = paused;
    }

    public List<Song> getHistory() {
        return history;
    }

    public Song getCurrentSong() {
        return currentSong;
    }

    public void setCurrentSong(Song currentSong) {
        this.currentSong = currentSong;
    }

    public double getCurrentDuration() {
        return currentDuration;
    }

    public void setCurrentDuration(double currentDuration) {
        this.currentDuration = currentDuration;
    }

    public void addSong(Song s)
    {
        if(songs.contains(s))
        {
            System.out.printf("%s is already present in the playlist",s.getSongName());
            return;
        }
        songs.add(s);
        System.out.printf("Successfully added song %s",s.getSongName());
    }
    public void removeSong(Song s)
    {
        if(!songs.contains(s))
        {
            System.out.printf("%s is already not present in the playlist",s.getSongName());
            return;
        }
        songs.remove(s);
        System.out.printf("Successfully removed song %s",s.getSongName());
    }
    public void addHistory(Song s)
    {
        history.add(s);
        System.out.printf("Successfully added song %s to history%n",s.getSongName());
    }
}
