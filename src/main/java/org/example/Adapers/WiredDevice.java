package org.example.Adapers;

import org.example.Entities.Song;

public class WiredDevice {
    public void playWiredDevice(Song s)
    {
        System.out.printf("Playing song : %s on wired device%n",s.getSongName());
    }
}
