package org.example.Strategy;

import org.example.Entities.Playlist;
import org.example.Entities.Song;
import org.example.Managers.DeviceManager;

public abstract class IPlaylistStrategy {
    public void playCurrentSong(DeviceManager manager, Playlist playlist)
    {
        Song currentSong = playlist.getCurrentSong();
        if (currentSong == null) {
            System.out.println("No song selected.");
            return;
        }
        manager.playSong(currentSong);

        double duration = playlist.getCurrentDuration();
        long totalmillis = (long)(duration * 1000);
        long start = System.currentTimeMillis();

        try {
            while (true)
            {
                if(playlist.isPaused())
                {
                    System.out.println("Current playlist " + playlist.getName() + " is paused");
                    return;
                }
                long elapsed = System.currentTimeMillis() - start;
                duration = elapsed;
                playlist.setCurrentDuration(duration);

                if(totalmillis <= elapsed)
                {
                    System.out.println("Song " + currentSong.getSongName() + " has been finished");
                    playlist.addHistory(currentSong);
                    break;
                }

                if(elapsed > 0 && elapsed > 1000)
                {
                    System.out.println("Elapsed: " + (elapsed / 1000.0) + "s");
                    System.out.println("Continuing song: " + currentSong.getSongName());
                }
                Thread.sleep(100); // small sleep chunk
            }
        } catch (InterruptedException e)
        {
            Thread.currentThread().interrupt();
            System.out.println("Song interrupted");
        }
    }
    abstract public void startPlayList(Playlist playlist, DeviceManager manager);
}
