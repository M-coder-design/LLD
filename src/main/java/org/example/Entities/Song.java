package org.example.Entities;

public class Song {
    private String id;
    private String name;
    private String artist;
    private double duration;
    public Song(String name, String artist, double duration)
    {
        this.id = String.format("%s_%s_%.2f%n",name,artist,duration);
        this.name = name;
        this.artist = artist;
        this.duration = duration;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getArtist() {
        return artist;
    }

    public double getDuration() {
        return duration;
    }
}
