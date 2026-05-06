package org.example.Strategy;

import org.example.Entities.Playlist;
import org.example.Entities.Song;
import org.example.Managers.DeviceManager;

import java.util.Random;

public class RandomPlaylist extends IPlaylistStrategy{
    @Override
    public void startPlayList(Playlist playlist, DeviceManager manager) {
        Song currentSong = playlist.getCurrentSong();
        if(currentSong!=null)
        {
            System.out.println("Playing song " + playlist.getCurrentSong().getSongName() + " from playlist " + playlist.getName());
            playCurrentSong(manager, playlist);
            if(playlist.isPaused())
            {
                return;
            }
            playlist.setCurrentSong(null);
            playlist.setCurrentDuration(0.0);
        }
        int currentSize = playlist.getSongs().size()-1;
        while(currentSize > 0)
        {
            int num = new Random().nextInt(currentSize);
            Song song = playlist.getSongs().get(num);
            System.out.println("Starting song: " + song.getSongName() + " from playlist: " + playlist.getName());
            playlist.setCurrentSong(song);
            playlist.setCurrentDuration(song.getDuration());
            playlist.removeSong(song);
            playCurrentSong(manager,playlist);
            currentSize--;
            if(playlist.isPaused())
            {
                return;
            }
        }
    }
}
