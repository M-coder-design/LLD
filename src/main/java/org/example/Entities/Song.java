package org.example.Entities;

import java.util.Objects;

public class Song {
    private String songName;
    private double duration;
    public Song(String songName, double duration)
    {
        this.songName = songName;
        this.duration = duration;
    }

    public String getSongName() {
        return songName;
    }

    public double getDuration() {
        return duration;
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

        Song song = (Song) o;
        return Objects.equals(song.getSongName(), songName);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(songName);
    }
}
